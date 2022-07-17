package co.egen.somch.lis.service.patientTest;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailForResultProjection;
import co.egen.somch.lis.dto.projection.PatientTestResultProjection;
import co.egen.somch.lis.dto.projection.QPatientTestDetailForResultProjection;
import co.egen.somch.lis.dto.projection.QPatientTestResultProjection;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.repository.PatientTestRepository;
import co.egen.somch.lis.service.predicate.PatientTestPredicate;
import co.egen.somch.lis.utils.Utils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Slf4j
@AllArgsConstructor
@Service
public class PatientTestServiceImpl implements PatientTestService {
    private final PatientTestRepository patientTestRepository;
    private final EntityManager entityManager;

    @Override
    public PatientTestDto save(PatientTestDto patientTestDto) {
        return null;
    }

    @Override
    public PatientTestDto update(PatientTestDto patientTestDto) {
        return null;
    }

    @Override
    public void delete(String id) {
        patientTestRepository.deleteById(id);
    }

    @Override
    public PatientTestDto getById(String id) {
        if(StringUtils.isBlank(id)) {
            throw new NotFoundException(String.format("patientId cannot be empty [%s]",id));
        }
        PatientTest patientTest = patientTestRepository.findById(id).orElseThrow();
        var patientTestDto= new PatientTestDto();
        BeanUtils.copyProperties(patientTest, patientTestDto);
        return patientTestDto;
    }

    @Override
    public PatientTestDto searchPatientTest(PatientTestDto patientTestDto) {
        Predicate predicate = PatientTestPredicate.searchPatientTest(patientTestDto);
        var patientTestDto1= new PatientTestDto();
        BeanUtils.copyProperties(patientTestRepository.findOne(predicate).orElseThrow(), patientTestDto1);
        return patientTestDto1;
    }

    @Override
    public List<PatientTestDetailForResultProjection> searchPatientTestForTestResult(String patientTestId, String testItemId) {
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QTestReferenceValue qTestReferenceValue = QTestReferenceValue.testReferenceValue;
        final QAnalyzerAttributeNew qAnalyzerAttributeNew = QAnalyzerAttributeNew.analyzerAttributeNew;
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTest.id.containsIgnoreCase(patientTestId));
        booleanBuilder.and(qPatientTestDetail.testItem.id.containsIgnoreCase(testItemId));

        final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);

        patientTestJPAQuery.from(qPatientTest)
                .join(qPatientTest.patientTestDetailList, qPatientTestDetail)
                .join(qPatientTestDetail.testItem, qTestItem)
                .join(qTestItem.testItemAttributeList, qTestItemAttribute)
                .leftJoin(qTestItemAttribute.testItemAttributeGroup, qTestItemAttributeGroup)
                .leftJoin(qTestItemAttribute.analyzerAttributeNewList, qAnalyzerAttributeNew)
                .leftJoin(qTestItemAttribute.testReferenceValueList, qTestReferenceValue)
                .where(booleanBuilder);

        List<PatientTestDetailForResultProjection> patientTestDetailForResultProjections =
                patientTestJPAQuery.select(new QPatientTestDetailForResultProjection(
                        qPatientTest.id,
                        qTestItemAttribute.id,
                        qPatientTest.invoiceId,
                        qPatientTestDetail.invoiceDetailId,
                        qPatientTestDetail.testItemId,
                        qAnalyzerAttributeNew.analyzerNo,
                        qTestItemAttribute.attributeGroupSerialNo,
                        qTestItemAttribute.attributeGroupId,
                        qTestItemAttribute.attributeName,
                        qAnalyzerAttributeNew.machineAttribute,
                        qAnalyzerAttributeNew.analyzerName,
                        qTestItemAttribute.resultUnit,
                        qTestItemAttributeGroup.id,
                        qTestReferenceValue.id,
                        qTestReferenceValue.normalResult,
                        qTestItemAttributeGroup.attributeGroupSerialNo,
                        qTestItemAttribute.measurementUnit,
                        qTestItem.departmentId,
                        qTestItem.departmentName,
                        qTestItem.urgentReportTime,
                        qPatientTestDetail.id,
                        qTestReferenceValue.normalResult,
                        qTestItem.testTemplate.id
                )).fetch();

        return patientTestDetailForResultProjections;

    }

    @Override
    public List<PatientTestResultProjection> getPatientTestForTestResult(String patientTestId, String testItemId) {
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTest.id.eq(patientTestId));
        booleanBuilder.and(qTestItem.id.eq(testItemId));

        final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);

        patientTestJPAQuery.from(qPatientTest)
                .join(qPatientTest.patientTestDetailList, qPatientTestDetail)
                .join(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qTestItem.patientTestResultList, qPatientTestResult)
                .leftJoin(qPatientTestResult.testItemAttributeGroup, qTestItemAttributeGroup)
                .where(booleanBuilder);
        try {
            List<PatientTestResultProjection> patientTestResultProjections =
                    /*patientTestJPAQuery.select(
                            new QPatientTestResultProjection(
                            Objects.nonNull(qPatientTest)? qPatientTest.patientName : null,
                            Objects.nonNull(qPatientTest)? qPatientTest.dob : null,
                            Objects.nonNull(qPatientTest)? qPatientTest.genderName : null,
                            Objects.nonNull(qPatientTest)? qPatientTest.patientNcId : null,
                            null,
                            null,
                            null,
                            null,
                            null,
                            Objects.nonNull(qPatientTest)? qPatientTest.invoiceNcId : null,
                            null,
                            Objects.nonNull(qTestItem)? qTestItem.itemName : null,
                            Objects.nonNull(qPatientTestResult)? qPatientTestResult.result : null,
                            Objects.nonNull(qPatientTestResult)? qPatientTestResult.unit : null,
                            Objects.nonNull(qPatientTestResult)? qPatientTestResult.normalRange : null,
                            Objects.nonNull(qPatientTestResult)? qPatientTestResult.attributeName : null,
                            Objects.nonNull(qTestItemAttributeGroup)? qTestItemAttributeGroup.attributeGroupName : null,
                            Objects.nonNull(qTestItem)? qTestItem.departmentName : null
                    )).fetch();*/
                    patientTestJPAQuery.select(
                            new QPatientTestResultProjection(
                                    Objects.nonNull(qTestItem)? qTestItem.itemName : null,
                                    Objects.nonNull(qPatientTestResult)? qPatientTestResult.result : null,
                                    Objects.nonNull(qPatientTestResult)? qPatientTestResult.unit : null,
                                    Objects.nonNull(qPatientTestResult)? qPatientTestResult.normalRange : null

                            )).fetch();





            /*return patientTestResultProjections.stream().map(patientTestResultProjection ->
                            patientTestResultProjection.setAge(Utils.getAge(patientTestResultProjection.getDob().toLocalDate())))
                    .collect(Collectors.toList());*/
            return patientTestResultProjections;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        throw new RuntimeException("Ex");

    }
}
