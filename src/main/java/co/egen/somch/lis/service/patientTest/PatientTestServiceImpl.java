package co.egen.somch.lis.service.patientTest;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.QAnalyzerAttributeNew;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QPatientTestResult;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.QTestItemAttribute;
import co.egen.somch.lis.entity.QTestItemAttributeGroup;
import co.egen.somch.lis.entity.QTestReferenceValue;
import co.egen.somch.lis.entity.QTestSample;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.PatientTestDetailForResultProjection;
import co.egen.somch.lis.projection.PatientTestResultProjectionTwo;
import co.egen.somch.lis.projection.QPatientTestDetailForResultProjection;
import co.egen.somch.lis.projection.QPatientTestResultProjectionTwo;
import co.egen.somch.lis.projection.QTestUUIDGenerateHelperProjection;
import co.egen.somch.lis.projection.TestUUIDGenerateHelperProjection;
import co.egen.somch.lis.proxy.support.BillingSupport;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.repository.PatientTestRepository;
import co.egen.somch.lis.request_dto.PathologyReportRequestDto;
import co.egen.somch.lis.service.predicate.PatientTestPredicate;
import co.egen.somch.lis.service.transform.PatientTestTransformService;
import co.egen.somch.lis.utils.Utils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import javassist.bytecode.DuplicateMemberException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@AllArgsConstructor
@Service
public class PatientTestServiceImpl implements PatientTestService {
    private final PatientTestRepository patientTestRepository;
    private final EntityManager entityManager;
    private final PatientTestDetailRepository patientTestDetailRepository;
    private final BillingSupport billingSupport;
    private final CurrentEmployeeProvider currentEmployeeProvider;

    @Transactional
    @Override
    public PatientTestDto save(PatientTestDto patientTestDto) throws DuplicateMemberException {
        Optional<PatientTest> optionalPatientTest = patientTestRepository.findByInvoiceNcId(patientTestDto.getInvoiceNcId());
        if(optionalPatientTest.isPresent()) {
            throw new DuplicateMemberException("This invoice is already Exist!");
        }
        PatientTest patientTest = billingSupport.getPatientTestInfo(patientTestDto.getInvoiceId());
        patientTest = patientTestRepository.save(patientTest);
        String patientTestId = patientTest.getId();

        patientTest.getPatientTestDetailList().forEach(patientTestDetail -> {
            patientTestDetail.setPatientTest(new PatientTest().setId(patientTestId));
            patientTestDetail.setCanceled(Integer.getInteger(StatusEnum.NOT_CANCELED.getValue()));
        });

        patientTestDetailRepository.saveAll(patientTest.getPatientTestDetailList());
        return PatientTestTransformService.toPatientTestDto(patientTest, new PatientTestDto());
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
        if (StringUtils.isBlank(id)) {
            throw new NotFoundException(String.format("patientId cannot be empty [%s]", id));
        }
        PatientTest patientTest = patientTestRepository.findById(id).orElseThrow();
        var patientTestDto = new PatientTestDto();
        BeanUtils.copyProperties(patientTest, patientTestDto);
        return patientTestDto;
    }

    @Override
    public PatientTestDto getByTestDetailId(String patientTestDetailId) {
        PatientTestDetail patientTestDetail = patientTestDetailRepository.findById(patientTestDetailId).orElseThrow(() -> new co.egen.somch.lis.exception.NotFoundException("test detail", "id", patientTestDetailId));

        if (StringUtils.isBlank(patientTestDetail.getPatientTestId())) {
            throw new NotFoundException(String.format("patientId cannot be empty [%s]", patientTestDetail.getPatientTestId()));
        }
        PatientTest patientTest = patientTestRepository.findById(patientTestDetail.getPatientTestId()).orElseThrow(() -> new co.egen.somch.lis.exception.NotFoundException("patientTest", "id", patientTestDetailId));
        var patientTestDto = new PatientTestDto();
        BeanUtils.copyProperties(patientTest, patientTestDto);
        return patientTestDto;
    }

    @Override
    public PatientTestDto searchPatientTest(PatientTestDto patientTestDto) {
        Predicate predicate = PatientTestPredicate.searchPatientTest(patientTestDto);
        var patientTestDto1 = new PatientTestDto();
        PatientTest patientTest = patientTestRepository.findOne(predicate).orElseThrow();
        BeanUtils.copyProperties(patientTest, patientTestDto1);
        return patientTestDto1.setAge(Utils.getAge(patientTest.getDob()));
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
        booleanBuilder.and(qTestItemAttribute.enabled.eq(true));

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
                        qTestItem.testTemplate.id,
                        qTestItemAttribute.showInd
                )).fetch();

        return patientTestDetailForResultProjections;

    }

    @Override
    public List<PatientTestResultProjectionTwo> getPatientTestForTestResult(PathologyReportRequestDto pathologyReportRequestDto) {
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
        final QTestSample qTestSample = QTestSample.testSample;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTest.id.eq(pathologyReportRequestDto.getPatientTestId()));
        booleanBuilder.and(qTestItem.departmentId.eq(pathologyReportRequestDto.getDepartmentId()));
        booleanBuilder.and(qTestItem.sampleId.eq(pathologyReportRequestDto.getSampleId()));
        booleanBuilder.and(qTestItem.testTemplateId.eq(pathologyReportRequestDto.getTestTemplateId()));
        booleanBuilder.and(qTestItem.reportGroup.eq(pathologyReportRequestDto.getReportGroup()));
        booleanBuilder.and(qPatientTestResult.showInd.eq(1));
        booleanBuilder.and(qPatientTestResult.result.isNotNull());

        final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);

        patientTestJPAQuery.from(qPatientTest)
                .join(qPatientTest.patientTestDetailList, qPatientTestDetail)
                .join(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qTestItem.patientTestResultList, qPatientTestResult).on(qPatientTestDetail.id.eq(qPatientTestResult.patientTestDetailId))
                .leftJoin(qTestItem.testSample, qTestSample)
                .leftJoin(qPatientTestResult.testItemAttributeGroup, qTestItemAttributeGroup)
                .where(booleanBuilder)
                .orderBy(qTestItem.itemName.asc())
                .orderBy(qTestItemAttributeGroup.attributeGroupName.asc())
                .orderBy(qTestItemAttributeGroup.attributeGroupSerialNo.asc());

//        patientTestJPAQuery.from(qPatientTest)
//                .leftJoin(qPatientTestDetail).on(qPatientTestDetail.patientTestId.eq(qPatientTest.id))
//                .leftJoin(qTestItem).on(qPatientTestDetail.testItemId.eq(qTestItem.id))
//                .leftJoin(qTestItem.patientTestResultList, qPatientTestResult)
//                .leftJoin(qTestItem.testSample, qTestSample)
//                .leftJoin(qPatientTestResult.testItemAttributeGroup, qTestItemAttributeGroup)
//                .where(booleanBuilder)
//                .orderBy(qTestItemAttributeGroup.attributeGroupName.asc())
//                .orderBy(qTestItemAttributeGroup.attributeGroupSerialNo.asc());

        List<PatientTestResultProjectionTwo> patientTestResultProjectionTwos =
                patientTestJPAQuery.select(
                        new QPatientTestResultProjectionTwo(
                                Objects.nonNull(qTestItem) ? qTestItem.itemName : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.result : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.result1 : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.result2 : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.unit : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.normalRange : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.attributeName : null,
                                Objects.nonNull(qTestItemAttributeGroup) ? qTestItemAttributeGroup.attributeGroupName : null,
                                Objects.nonNull(qTestItemAttributeGroup) ? qTestItemAttributeGroup.attributeGroupSerialNo : null,
                                Objects.nonNull(qTestItem) ? qTestItem.departmentName : null,
                                Objects.nonNull(qTestSample) ? qTestSample.sampleName : null,
                                Objects.nonNull(qTestItem) ? qTestItem.id : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.finalizedBy : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.verifiedBy : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.preparedBy : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.id : null
                        )).fetch();





            /*return patientTestResultProjections.stream().map(patientTestResultProjection ->
                            patientTestResultProjection.setAge(Utils.getAge(patientTestResultProjection.getDob().toLocalDate())))
                    .collect(Collectors.toList());*/
        return patientTestResultProjectionTwos;

    }

    @Override
    public List<PatientTestResultProjectionTwo> getPatientTestForReportByUUID(PathologyReportRequestDto pathologyReportRequestDto) {
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
        final QTestSample qTestSample = QTestSample.testSample;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTestDetail.reportUUID.eq(pathologyReportRequestDto.getReportUUID()));
        booleanBuilder.and(qTestItem.reportGroup.eq(pathologyReportRequestDto.getReportGroup()));
        booleanBuilder.and(qPatientTestResult.showInd.eq(1));
        booleanBuilder.and(qPatientTestResult.result.isNotNull());


        final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);

        patientTestJPAQuery.from(qPatientTest)
                .join(qPatientTest.patientTestDetailList, qPatientTestDetail)
                .join(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qTestItem.patientTestResultList, qPatientTestResult).on(qPatientTestDetail.id.eq(qPatientTestResult.patientTestDetailId))
                .leftJoin(qTestItem.testSample, qTestSample)
                .leftJoin(qPatientTestResult.testItemAttributeGroup, qTestItemAttributeGroup)
                .where(booleanBuilder)
                .orderBy(qTestItem.itemName.asc())
                .orderBy(qTestItemAttributeGroup.attributeGroupName.asc())
                .orderBy(qTestItemAttributeGroup.attributeGroupSerialNo.asc());

        List<PatientTestResultProjectionTwo> patientTestResultProjectionTwos =
                patientTestJPAQuery.select(
                        new QPatientTestResultProjectionTwo(
                                Objects.nonNull(qTestItem) ? qTestItem.itemName : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.result : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.result1 : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.result2 : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.unit : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.normalRange : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.attributeName : null,
                                Objects.nonNull(qTestItemAttributeGroup) ? qTestItemAttributeGroup.attributeGroupName : null,
                                Objects.nonNull(qTestItemAttributeGroup) ? qTestItemAttributeGroup.attributeGroupSerialNo : null,
                                Objects.nonNull(qTestItem) ? qTestItem.departmentName : null,
                                Objects.nonNull(qTestSample) ? qTestSample.sampleName : null,
                                Objects.nonNull(qTestItem) ? qTestItem.id : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.finalizedBy : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.verifiedBy : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.preparedBy : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.id : null
                        )).fetch();





            /*return patientTestResultProjections.stream().map(patientTestResultProjection ->
                            patientTestResultProjection.setAge(Utils.getAge(patientTestResultProjection.getDob().toLocalDate())))
                    .collect(Collectors.toList());*/
        return patientTestResultProjectionTwos;

    }

    @Override
    public List<PatientTestResultProjectionTwo> getPatientTestByReportByUUIDForMicrobiology(PathologyReportRequestDto pathologyReportRequestDto) {
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
        final QTestSample qTestSample = QTestSample.testSample;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTestDetail.reportUUID.eq(pathologyReportRequestDto.getReportUUID()));
        booleanBuilder.and(qTestItem.reportGroup.eq(pathologyReportRequestDto.getReportGroup()));
        booleanBuilder.and(qPatientTestResult.showInd.eq(1));


        final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);

        patientTestJPAQuery.from(qPatientTest)
                .join(qPatientTest.patientTestDetailList, qPatientTestDetail)
                .join(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qTestItem.patientTestResultList, qPatientTestResult).on(qPatientTestDetail.id.eq(qPatientTestResult.patientTestDetailId))
                .leftJoin(qTestItem.testSample, qTestSample)
                .leftJoin(qPatientTestResult.testItemAttributeGroup, qTestItemAttributeGroup)
                .where(booleanBuilder)
                .orderBy(qTestItem.itemName.asc())
                .orderBy(qTestItemAttributeGroup.attributeGroupName.asc())
                .orderBy(qTestItemAttributeGroup.attributeGroupSerialNo.asc());

        List<PatientTestResultProjectionTwo> patientTestResultProjectionTwos =
                patientTestJPAQuery.select(
                        new QPatientTestResultProjectionTwo(
                                Objects.nonNull(qTestItem) ? qTestItem.itemName : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.result1 : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.result2 : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.result3 : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.unit : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.normalRange : null,
                                Objects.nonNull(qPatientTestResult) ? qPatientTestResult.attributeName : null,
                                Objects.nonNull(qTestItemAttributeGroup) ? qTestItemAttributeGroup.attributeGroupName : null,
                                Objects.nonNull(qTestItemAttributeGroup) ? qTestItemAttributeGroup.attributeGroupSerialNo : null,
                                Objects.nonNull(qTestItem) ? qTestItem.departmentName : null,
                                Objects.nonNull(qTestSample) ? qTestSample.sampleName : null,
                                Objects.nonNull(qTestItem) ? qTestItem.id : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.finalizedBy : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.verifiedBy : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.preparedBy : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.id : null
                        )).fetch();
        return patientTestResultProjectionTwos;

    }

    @Override
    public void generatingUUIDForSameDepartmentReports(String patientTestId) {

        QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        QTestItem qTestItem = QTestItem.testItem;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTestDetail.patientTestId.eq(patientTestId));

        final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);

        patientTestJPAQuery.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testItem, qTestItem)
                .where(booleanBuilder);

        List<TestUUIDGenerateHelperProjection> testUUIDGenerateHelperProjections =
                patientTestJPAQuery.select(new QTestUUIDGenerateHelperProjection(
                        qPatientTestDetail.id,
                        qPatientTestDetail.departmentId,
                        qTestItem.testTemplateId,
                        qTestItem.sampleId,
                        qPatientTestDetail.patientTestId,
                        qTestItem.reportGroup,
                        qPatientTestDetail.reportUUID,
                        qTestItem.subTemplateId
                )).fetch();

        var groupOnePatientTestDetails = testUUIDGenerateHelperProjections.stream()
                .filter(testUUIDGenerateHelperProjection -> null != testUUIDGenerateHelperProjection.getReportGroup() && testUUIDGenerateHelperProjection.getReportGroup() == 1)
                .collect(Collectors.toList());
        var groupZeroPatientTestDetailsIds = testUUIDGenerateHelperProjections.stream()
                .filter(testUUIDGenerateHelperProjection -> testUUIDGenerateHelperProjection.getReportGroup() == null || testUUIDGenerateHelperProjection.getReportGroup() == 0)
                .map(TestUUIDGenerateHelperProjection::getPatientTestDetailId)
                .collect(Collectors.toList());

        var uniquePatientTestResult = groupOnePatientTestDetails.stream().filter(Utils.distinctByKeys(TestUUIDGenerateHelperProjection::getDepartmentId, TestUUIDGenerateHelperProjection::getTestTemplateId,
                TestUUIDGenerateHelperProjection::getReportGroup, TestUUIDGenerateHelperProjection::getSampleId, TestUUIDGenerateHelperProjection::getPatientTestId, TestUUIDGenerateHelperProjection::getSubTemplateId)).collect(Collectors.toList());

        for (var testUUIDGenerateHelperProjection : uniquePatientTestResult) {
            List<String> ids = new ArrayList<>();
            String uuid = StringUtils.EMPTY;
            for (TestUUIDGenerateHelperProjection testUUIDGenerateHelperProjection1 : groupOnePatientTestDetails) {
                if (testUUIDGenerateHelperProjection.getDepartmentId().equalsIgnoreCase(testUUIDGenerateHelperProjection1.getDepartmentId()) &&
                        testUUIDGenerateHelperProjection.getTestTemplateId().equalsIgnoreCase(testUUIDGenerateHelperProjection1.getTestTemplateId()) &&
                        testUUIDGenerateHelperProjection.getSampleId().equalsIgnoreCase(testUUIDGenerateHelperProjection1.getSampleId()) &&
                        testUUIDGenerateHelperProjection.getPatientTestId().equalsIgnoreCase(testUUIDGenerateHelperProjection1.getPatientTestId()) &&
                        testUUIDGenerateHelperProjection.getReportGroup().equals(testUUIDGenerateHelperProjection1.getReportGroup()) &&
                        testUUIDGenerateHelperProjection.getSubTemplateId().equals(testUUIDGenerateHelperProjection1.getSubTemplateId())) {
                    if (StringUtils.isNotBlank(uuid) && StringUtils.isNotBlank(testUUIDGenerateHelperProjection1.getUniqueId())) {
                        uuid = testUUIDGenerateHelperProjection1.getUniqueId();
                    } else if (StringUtils.isBlank(uuid)) {
                        uuid = reportIdGenerator();
                    }
                    ids.add(testUUIDGenerateHelperProjection1.getPatientTestDetailId());
                }
            }
            if (ids.size() > 0) {
                List<PatientTestDetail> patientTestDetails = listOfIdWisePatientTestDetail(ids);
                String finalUuid = uuid;
                patientTestDetails.forEach(patientTestDetail -> {
                    patientTestDetail.setReportUUID(finalUuid);
                });
                if (patientTestDetails.size() > 0)
                    patientTestDetailRepository.saveAll(patientTestDetails);
            }
        }
        if (groupZeroPatientTestDetailsIds.size() > 0) {
            List<PatientTestDetail> patientTestDetailList = listOfIdWisePatientTestDetail(groupZeroPatientTestDetailsIds);
            if (patientTestDetailList.size() > 0) {
                patientTestDetailList.forEach(patientTestDetail -> {
                    patientTestDetail.setReportUUID(reportIdGenerator());
                });
                patientTestDetailRepository.saveAll(patientTestDetailList);
            }
        }
    }

    public List<PatientTestDetail> listOfIdWisePatientTestDetail(List<String> ids) {
        final JPAQuery<PatientTestDetail> patientTestDetailJPAQuery = new JPAQuery<>(entityManager);
        QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        return patientTestDetailJPAQuery.from(qPatientTestDetail).where(qPatientTestDetail.id.in(ids)).fetch();

    }

    public String reportIdGenerator() {
        LocalDate localDate = LocalDate.now();
        String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
        String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
        //String date = localDate.format(DateTimeFormatter.ofPattern("dd"));
        //String millis = String.valueOf((System.currentTimeMillis() % 1000));
        String reportUUIDValue = "P" + "01" + year + month;
        var patientTestDetailDb = this.getFirstReportIdByReportUUID(reportUUIDValue);
        String reportUUIDAuto;
        if (null != patientTestDetailDb) {
            reportUUIDAuto = reportUUIDValue + StringUtil.joinerStringLastPartIncrement(patientTestDetailDb.getReportUUID(), 6, 1);
        } else {
            reportUUIDAuto = reportUUIDValue + StringUtil.intToZeroAddedString(1, 6);
        }
        return reportUUIDAuto;
    }

    private PatientTestDetail getFirstReportIdByReportUUID(String barcodeValue) {
        synchronized (this) {
            final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
            final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

            return query.from(qPatientTestDetail)
                    .where(
                            qPatientTestDetail.reportUUID.startsWith(barcodeValue)
                    )
                    .orderBy(qPatientTestDetail.reportUUID.desc())
                    .fetchFirst();
        }
    }
    @Override
    public List<String> cancelBilling(List<String> invoiceDetailIdList) {

        QPatientTestDetail ptd = QPatientTestDetail.patientTestDetail;
        BooleanBuilder bb = new BooleanBuilder();
        bb.and(ptd.invoiceDetailId.in(invoiceDetailIdList));
        BooleanBuilder bb1 = new BooleanBuilder();
        bb1.or(ptd.status.eq(PathologyStatusEnum.PENDING.getValue()));
        bb1.or(ptd.status.eq(PathologyStatusEnum.SAMPLE_COLLECTION.getValue()));
        bb1.or(ptd.status.eq(PathologyStatusEnum.SAMPLE_RECEIVED.getValue()));
        bb.and(bb1);

        var patientTestDetailIterable = patientTestDetailRepository.findAll(bb);

        patientTestDetailIterable.forEach(patientTestDetail -> patientTestDetail
                .setCanceled(Integer.getInteger(StatusEnum.CANCELED.getValue()))
                .setCanceledBy(currentEmployeeProvider.getCurrentEmployee().getId())
                .setCanceledAt(LocalDateTime.now()));

        var patientTestDetailList = patientTestDetailRepository.saveAll(patientTestDetailIterable);
        return patientTestDetailList.stream().map(PatientTestDetail::getInvoiceDetailId).collect(Collectors.toList());
    }

}
