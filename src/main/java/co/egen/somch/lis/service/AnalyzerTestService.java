package co.egen.somch.lis.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.controller.requestDto.AnalyzerTestOrderDto;
import co.egen.somch.lis.controller.requestDto.AnalyzerTestResultDto;
import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.projection.AnalyzerTestOrderProjection;
import co.egen.somch.lis.projection.PatientTestResultProjection;
import co.egen.somch.lis.projection.QAnalyzerTestOrderProjection;
import co.egen.somch.lis.projection.QPatientTestResultProjection;
import co.egen.somch.lis.repository.*;
import co.egen.somch.lis.service.transform.PatientTestResultTransformService;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@org.springframework.transaction.annotation.Transactional
public class AnalyzerTestService {

  private final PatientTestDetailRepository patientTestDetailRepository;
  private final PatientTestResultRepository patientTestResultRepository;
  private final TestItemRepository testItemRepository;
  private final TestItemAttributeRepository testItemAttributeRepository;
  private final TestItemAttributeGroupRepository testItemAttributeGroupRepository;
  private final EntityManager entityManager;

  public List<AnalyzerTestOrderProjection> getAnalyzerTestOrder(AnalyzerTestOrderDto analyzerTestOrderDto) {
    QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
    QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;

    JPAQuery<AnalyzerAttributeAligning> query = new JPAQuery<>(entityManager);
    List<AnalyzerTestOrderProjection> analyzerTestOrderList = query
        .select(new QAnalyzerTestOrderProjection(
            qSampleCollection.barcodeUid,
            qAnalyzerAttributeAligning.analyzerAttributeUid,
            qAnalyzerAttributeAligning.analyzerAttributeName))
        .from(qPatientTestDetail)
        .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection)
        .join(qTestItemAttribute).on(qTestItemAttribute.testItemId.eq(qPatientTestDetail.testItemId))
        .join(qAnalyzerAttributeAligning).on(qAnalyzerAttributeAligning.testAttributeId.eq(qTestItemAttribute.id))
        .where(qSampleCollection.barcodeUid.eq(analyzerTestOrderDto.getBarcodeUid())
            .and(qPatientTestDetail.status.in(PathologyStatusEnum.SAMPLE_COLLECTION, PathologyStatusEnum.SAMPLE_RECEIVED,
                PathologyStatusEnum.RESULT_ENTRY, PathologyStatusEnum.REPORT_VERIFIED, PathologyStatusEnum.REPORT_ADDENDUM))
            .and(qAnalyzerAttributeAligning.analyzerUid.equalsIgnoreCase(analyzerTestOrderDto.getAnalyzerUid()))
            .and(qAnalyzerAttributeAligning.analyzerEnabled.eq(true))
            .and(qAnalyzerAttributeAligning.analyzerAttributeEnabled.eq(true))
            .and(qAnalyzerAttributeAligning.enabled.eq(true))
        )
        .fetch();
    return analyzerTestOrderList;
  }

  public PatientTestResultDto saveAnalyzerTestResult(AnalyzerTestResultDto analyzerTestResultDto) {
    savePatientTestAttributeToPatientTestResult(analyzerTestResultDto);
    QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
    QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;
    QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
    JPAQuery<PatientTestResult> query = new JPAQuery<>(entityManager);
    var patientTestResult = query
        .from(qPatientTestResult)
        .leftJoin(qPatientTestResult.patientTestDetail, qPatientTestDetail)
        .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection)
        .join(qAnalyzerAttributeAligning).on(qAnalyzerAttributeAligning.testAttributeId.eq(qPatientTestResult.testItemAttributeId))
        .where(qSampleCollection.barcodeUid.eq(analyzerTestResultDto.getBarcodeUid())
            .and(qPatientTestDetail.status.in(PathologyStatusEnum.SAMPLE_COLLECTION, PathologyStatusEnum.SAMPLE_RECEIVED,
                PathologyStatusEnum.RESULT_ENTRY, PathologyStatusEnum.REPORT_VERIFIED, PathologyStatusEnum.REPORT_ADDENDUM))
            .and(qAnalyzerAttributeAligning.analyzerAttributeUid.equalsIgnoreCase(analyzerTestResultDto.getAnalyzerAttributeUid())
                .or(qAnalyzerAttributeAligning.analyzerAttributeName.endsWithIgnoreCase(analyzerTestResultDto.getAnalyzerAttributeName())))
            .and(qAnalyzerAttributeAligning.analyzerUid.equalsIgnoreCase(analyzerTestResultDto.getAnalyzerUid()))
            .and(qAnalyzerAttributeAligning.analyzerEnabled.eq(true))
            .and(qAnalyzerAttributeAligning.analyzerAttributeEnabled.eq(true))
            .and(qAnalyzerAttributeAligning.enabled.eq(true))
        )
        .fetchFirst();
    if (ObjectUtils.isEmpty(patientTestResult)) {
      throw new NotFoundException("Not Found");
    }
    if (ObjectUtils.isNotEmpty(patientTestResult)) {
      QAnalyzer qAnalyzer = QAnalyzer.analyzer;
      JPAQuery<Analyzer> analyzerQuery = new JPAQuery<>(entityManager);
      var analyzer = analyzerQuery.from(qAnalyzer)
          .where(qAnalyzer.analyzerUid.eq(analyzerTestResultDto.getAnalyzerUid()))
          .fetchOne();
      if (ObjectUtils.isNotEmpty(analyzer)) {
        patientTestResult.setAnalyzerId(analyzer.getId());
        patientTestResult.setOriginalResult(analyzerTestResultDto.getAnalyzerAttributeResult());
        patientTestResult.setResult(analyzerTestResultDto.getAnalyzerAttributeResult());
        patientTestResult.setTestResultDate(analyzerTestResultDto.getAnalyzerAttributeResultAt());
      }
      patientTestResultRepository.save(patientTestResult);
      return PatientTestResultTransformService.toPatientTestResultDto(patientTestResult);
    } else {
      return null;
    }
  }

  public void savePatientTestAttributeToPatientTestResult(AnalyzerTestResultDto analyzerTestResultDto) {
    QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
    QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
    QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
    QTestReferenceValue qTestReferenceValue=QTestReferenceValue.testReferenceValue;
    JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
    var patientTestResultProjectionList = query
        .select(new QPatientTestResultProjection(qPatientTestDetail.id,
            qTestItemAttribute.testItemId, qTestItemAttribute.id, qTestItemAttribute.attributeSerialNo,
            qTestItemAttribute.attributeName, qTestItemAttribute.testItemAttributeGroupId,
            qTestItemAttribute.attributeGroupSerialNo,
            qTestItemAttribute.measurementUnit, qTestReferenceValue.normalResult,
            qTestItemAttribute.showInd
        ))
        .from(qPatientTestDetail)
        .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection)
        .join(qTestItemAttribute).on(qTestItemAttribute.testItemId.eq(qPatientTestDetail.testItemId))
        .leftJoin(qTestItemAttribute.testItemAttributeGroup, qTestItemAttributeGroup)
        .leftJoin(qTestItemAttribute.testReferenceValueList,qTestReferenceValue)
        .where(qSampleCollection.barcodeUid.eq(analyzerTestResultDto.getBarcodeUid())
            .and(qTestItemAttribute.enabled.eq(true))
            .and(qTestItemAttribute.id
                .notIn(JPAExpressions
                    .select(qPatientTestResult.testItemAttributeId).from(qPatientTestResult)
                    .where(qPatientTestResult.patientTestDetailId.eq(qPatientTestDetail.id))))
            .and(qPatientTestDetail.status.notIn(PathologyStatusEnum.REPORT_FINALIZED, PathologyStatusEnum.REPORT_PRINTED,
                PathologyStatusEnum.REPORT_RECEIVED, PathologyStatusEnum.REPORT_RECEIVED))
        )
        .fetch();
    for (PatientTestResultProjection patientTestResultProjection : patientTestResultProjectionList) {
      PatientTestResult patientTestResult = new PatientTestResult();
      PatientTestDetail patientTestDetail = patientTestDetailRepository.getById(patientTestResultProjection.getPatientTestDetailId());
      if (ObjectUtils.isNotEmpty(patientTestDetail)) {
        patientTestResult.setPatientTestDetail(patientTestDetail);
      }
      TestItem testItem = testItemRepository.getById(patientTestResultProjection.getTestItemId());
      if (ObjectUtils.isNotEmpty(testItem)) {
        patientTestResult.setTestItem(testItem);
      }
      patientTestResult.setTestItemAttributeId(patientTestResultProjection.getTestItemAttributeId());
      patientTestResult.setAttributeSerialNo(patientTestResultProjection.getAttributeSerialNo());
      patientTestResult.setAttributeName(patientTestResultProjection.getAttributeName());
      if (StringUtils.isNotBlank(patientTestResultProjection.getAttributeGroupId())) {
        TestItemAttributeGroup testItemAttributeGroup = testItemAttributeGroupRepository
            .getById(patientTestResultProjection.getAttributeGroupId());
        patientTestResult.setTestItemAttributeGroup(testItemAttributeGroup);
        patientTestResult.setAttributeGroupSerialNo(patientTestResultProjection.getAttributeGroupSerialNo());
      }
      patientTestResult.setUnit(patientTestResultProjection.getResultUnit());
      patientTestResult.setNormalRange(patientTestResultProjection.getNormalRange());
      patientTestResult.setShowInd(patientTestResultProjection.getShowInd());
      patientTestResultRepository.save(patientTestResult);
    }
  }

}
