package co.egen.somch.lis.service.patientTestResult;

import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QPatientTestResult;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.QTestItemAttribute;
import co.egen.somch.lis.entity.QTestItemAttributeGroup;
import co.egen.somch.lis.entity.QTestTemplate;
import co.egen.somch.lis.projection.PatientTestResultProjection;
import co.egen.somch.lis.projection.QPatientTestResultProjection;
import co.egen.somch.lis.repository.PatientTestResultRepository;
import co.egen.somch.lis.service.transform.PatientTestResultTransformService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class PatientTestResultServiceImpl implements PatientTestResultService {
    private final PatientTestResultRepository patientTestResultRepository;
    private final EntityManager entityManager;

    @Override
    public PatientTestResultDto savePatientTestResult(PatientTestResultDto patientTestResultDto) {
        PatientTestResult testItemAttributeGroup = PatientTestResultTransformService.toPatientTestResult(new PatientTestResult(), patientTestResultDto);
        return PatientTestResultTransformService.toPatientTestResultDto(patientTestResultRepository.save(testItemAttributeGroup), new PatientTestResultDto());
    }

    @Override
    public PatientTestResultDto updatePatientTestResult(PatientTestResultDto testItemAttributeGroupDto) {
        PatientTestResult testItemAttributeGroup = PatientTestResultTransformService.toPatientTestResult(new PatientTestResult(), testItemAttributeGroupDto);
        return PatientTestResultTransformService.toPatientTestResultDto(patientTestResultRepository.save(testItemAttributeGroup), new PatientTestResultDto());
    }

    @Override
    public void deletePatientTestResult(String id) {
        patientTestResultRepository.deleteById(id);
    }

    @Override
    public PatientTestResultProjection getPatientTestResult(String id) {
        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestTemplate qTestTemplate = QTestTemplate.testTemplate;
        final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QTestItem qTestItem = QTestItem.testItem;

        final JPAQuery<QPatientTestResult> qPatientTestResultJPAQuery = new JPAQuery<>(entityManager);
        return qPatientTestResultJPAQuery.from(qTestItemAttribute)
                .leftJoin(qPatientTestDetail).on(qPatientTestResult.patientTestDetail.id.eq(qPatientTestDetail.id))
                .leftJoin(qTestTemplate).on(qPatientTestResult.testTemplate.id.eq(qTestTemplate.id))
                .leftJoin(qTestItemAttribute).on(qPatientTestResult.testItemAttribute.id.eq(qTestItemAttribute.id))
                .leftJoin(qTestItemAttributeGroup).on(qPatientTestResult.testItemAttributeGroup.id.eq(qTestItemAttributeGroup.id))
                .leftJoin(qTestItem).on(qPatientTestResult.testItem.id.eq(qTestItem.id))
                .where(qPatientTestResult.id.eq(id)).select(new QPatientTestResultProjection(
                        qPatientTestResult.id,
                        qPatientTestDetail.id,
                        qTestTemplate.id,
                        qTestItem.id,
                        qTestItemAttribute.id,
                        qPatientTestResult.attributeSerialNo,
                        qTestItemAttribute.attributeName,
                        qPatientTestResult.attributeGroupSerialNo,
                        qTestItemAttributeGroup.id,
                        qPatientTestResult.testResult,
                        qPatientTestResult.lisTestResult,
                        qPatientTestResult.resultUnit,
                        qPatientTestResult.normalRange,
                        qPatientTestResult.testMethod,
                        qPatientTestResult.interpretation,
                        qPatientTestResult.reportComment,
                        qPatientTestResult.showInd,
                        qPatientTestResult.hideResultInd
                )).fetchFirst();
    }

    public List<PatientTestResultProjection> getAllPatientTestResult() {
        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QTestTemplate qTestTemplate = QTestTemplate.testTemplate;
        final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QTestItem qTestItem = QTestItem.testItem;

        final JPAQuery<QPatientTestResult> qPatientTestResultJPAQuery = new JPAQuery<>(entityManager);
        return qPatientTestResultJPAQuery.from(qTestItemAttribute)
                .leftJoin(qPatientTestDetail).on(qPatientTestResult.patientTestDetail.id.eq(qPatientTestDetail.id))
                .leftJoin(qTestTemplate).on(qPatientTestResult.testTemplate.id.eq(qTestTemplate.id))
                .leftJoin(qTestItemAttribute).on(qPatientTestResult.testItemAttribute.id.eq(qTestItemAttribute.id))
                .leftJoin(qTestItemAttributeGroup).on(qPatientTestResult.testItemAttributeGroup.id.eq(qTestItemAttributeGroup.id))
                .leftJoin(qTestItem).on(qPatientTestResult.testItem.id.eq(qTestItem.id))
                .select(new QPatientTestResultProjection(
                        qPatientTestResult.id,
                        qPatientTestDetail.id,
                        qTestTemplate.id,
                        qTestItem.id,
                        qTestItemAttribute.id,
                        qPatientTestResult.attributeSerialNo,
                        qTestItemAttribute.attributeName,
                        qPatientTestResult.attributeGroupSerialNo,
                        qTestItemAttributeGroup.id,
                        qPatientTestResult.testResult,
                        qPatientTestResult.lisTestResult,
                        qPatientTestResult.resultUnit,
                        qPatientTestResult.normalRange,
                        qPatientTestResult.testMethod,
                        qPatientTestResult.interpretation,
                        qPatientTestResult.reportComment,
                        qPatientTestResult.showInd,
                        qPatientTestResult.hideResultInd
                )).fetch();
    }


}
