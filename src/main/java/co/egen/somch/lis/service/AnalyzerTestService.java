package co.egen.somch.lis.service;

import co.egen.somch.lis.controller.requestDto.AnalyzerTestOrderDto;
import co.egen.somch.lis.controller.requestDto.AnalyzerTestResultDto;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.projection.AnalyzerTestOrderProjection;
import co.egen.somch.lis.projection.AnalyzerTestResultEntryProjection;
import co.egen.somch.lis.projection.QAnalyzerTestOrderProjection;
import co.egen.somch.lis.projection.QAnalyzerTestResultEntryProjection;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.repository.PatientTestResultRepository;
import co.egen.somch.lis.repository.TestItemAttributeGroupRepository;
import co.egen.somch.lis.repository.TestItemRepository;
import com.querydsl.core.types.dsl.Expressions;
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
public class AnalyzerTestService {

  private final PatientTestResultRepository patientTestResultRepository;
  private final PatientTestDetailRepository patientTestDetailRepository;
  private final TestItemRepository testItemRepository;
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
            .and(qPatientTestDetail.status.eq(PathologyStatusEnum.SAMPLE_COLLECTION))
            .and(qAnalyzerAttributeAligning.analyzerUid.equalsIgnoreCase(analyzerTestOrderDto.getAnalyzerUid()))
            .and(qAnalyzerAttributeAligning.analyzerEnabled.eq(true))
            .and(qAnalyzerAttributeAligning.analyzerAttributeEnabled.eq(true))
            .and(qAnalyzerAttributeAligning.enabled.eq(true))
        )
        .fetch();
    return analyzerTestOrderList;
  }

  public AnalyzerTestResultEntryProjection saveAnalyzerTestResult(AnalyzerTestResultDto analyzerTestResultDto) {

    QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
    QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
    QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;

    JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

    var patientTestResultEntry = query
        .select(new QAnalyzerTestResultEntryProjection(qPatientTestDetail.id, qAnalyzerAttributeAligning.analyzerId,
            qTestItemAttribute.testItemId, qTestItemAttribute.id, qTestItemAttribute.attributeSerialNo,
            qTestItemAttribute.attributeName, qTestItemAttribute.testItemAttributeGroupId,
            qTestItemAttribute.attributeGroupSerialNo, qTestItemAttribute.testItemAttributeGroup.attributeGroupName,
            Expressions.asString(analyzerTestResultDto.getAnalyzerAttributeResult()),
            Expressions.asString(analyzerTestResultDto.getAnalyzerAttributeResult()),
            Expressions.asString(analyzerTestResultDto.getAnalyzerAttributeResultUnit()), qTestItemAttribute.normalRange,
            Expressions.asBoolean(true)
        ))
        .from(qPatientTestDetail)
        .leftJoin(qPatientTestDetail.sampleCollection, qSampleCollection)
        .join(qTestItemAttribute).on(qTestItemAttribute.testItemId.eq(qPatientTestDetail.testItemId))
        .leftJoin(qTestItemAttribute.testItemAttributeGroup, qTestItemAttributeGroup)
        .join(qAnalyzerAttributeAligning).on(qAnalyzerAttributeAligning.testAttributeId.eq(qTestItemAttribute.id))
        .where(qSampleCollection.barcodeUid.eq(analyzerTestResultDto.getBarcodeUid())
            .and(qPatientTestDetail.status.eq(PathologyStatusEnum.SAMPLE_COLLECTION))
            .and(qAnalyzerAttributeAligning.analyzerAttributeUid.equalsIgnoreCase(analyzerTestResultDto.getAnalyzerAttributeUid()))
            .and(qAnalyzerAttributeAligning.analyzerUid.equalsIgnoreCase(analyzerTestResultDto.getAnalyzerUid()))
            .and(qAnalyzerAttributeAligning.analyzerEnabled.eq(true))
            .and(qAnalyzerAttributeAligning.analyzerAttributeEnabled.eq(true))
            .and(qAnalyzerAttributeAligning.enabled.eq(true))
        )
        .fetchFirst();

    if (ObjectUtils.isNotEmpty(patientTestResultEntry)) {
      PatientTestResult patientTestResult = new PatientTestResult();
      PatientTestDetail patientTestDetail=patientTestDetailRepository.getById(patientTestResultEntry.getPatientTestDetailId());
      if(ObjectUtils.isNotEmpty(patientTestDetail)){
        patientTestResult.setPatientTestDetail(patientTestDetail);
      }
      patientTestResult.setAnalyzerId(patientTestResultEntry.getAnalyzerId());

      TestItem testItem=testItemRepository.getById(patientTestResultEntry.getItemId());
      if(ObjectUtils.isNotEmpty(testItem)){
        patientTestResult.setTestItem(testItem);
      }
      patientTestResult.setTestItemAttributeId(patientTestResultEntry.getTestItemAttributeId());
      patientTestResult.setAttributeSerialNo(patientTestResultEntry.getAttributeSerialNo());
      patientTestResult.setAttributeName(patientTestResultEntry.getAttributeName());

      if(StringUtils.isNotBlank(patientTestResultEntry.getAttributeGroupId())){
        TestItemAttributeGroup testItemAttributeGroup=testItemAttributeGroupRepository.getById(patientTestResultEntry.getAttributeGroupId());
        patientTestResult.setTestItemAttributeGroup(testItemAttributeGroup);
        patientTestResult.setAttributeGroupSerialNo(testItemAttributeGroup.getAttributeGroupSerialNo());
      }
      patientTestResult.setOriginalResult(patientTestResultEntry.getOriginalResult());
      patientTestResult.setResult(patientTestResultEntry.getResult());
      patientTestResult.setUnit(patientTestResultEntry.getUnit());
      patientTestResult.setNormalRange(patientTestResultEntry.getNormalRange());
      patientTestResult.setShowInd(patientTestResultEntry.getShowInd());
      patientTestResultRepository.save(patientTestResult);
    }

    return patientTestResultEntry;
  }
}
