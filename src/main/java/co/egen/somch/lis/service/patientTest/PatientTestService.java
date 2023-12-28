package co.egen.somch.lis.service.patientTest;

import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.projection.PatientTestDetailForResultProjection;
import co.egen.somch.lis.projection.PatientTestResultProjectionTwo;
import co.egen.somch.lis.projection.QPatientTestDetailForResultProjection;
import co.egen.somch.lis.projection.QPatientTestResultProjectionTwo;
import co.egen.somch.lis.proxy.support.BillingSupport;
import co.egen.somch.lis.proxy.support.OpdSupport;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.repository.PatientTestRepository;
import co.egen.somch.lis.request_dto.PathologyReportRequestDto;
import co.egen.somch.lis.service.CommonService;
import co.egen.somch.lis.service.predicate.PatientTestDetailPredicate;
import co.egen.somch.lis.service.predicate.PatientTestPredicate;
import co.egen.somch.lis.service.transform.InvoiceTransform;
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
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Slf4j
@AllArgsConstructor
@Service
public class PatientTestService {

    private final PatientTestRepository patientTestRepository;
    private final EntityManager entityManager;
    private final PatientTestDetailRepository patientTestDetailRepository;
    private final BillingSupport billingSupport;
    private final OpdSupport opdSupport;
    private final CurrentEmployeeProvider currentEmployeeProvider;
    private final CommonService commonService;

    @Transactional
    public PatientTestDto saveWithDetailByInvoice(InvoiceDto invoiceDto) {

        Optional<PatientTest> optionalPatientTest = patientTestRepository.findByInvoiceNcIdOrInvoiceId(
                invoiceDto.getInvoiceNcId(), invoiceDto.getId());
        if (optionalPatientTest.isPresent()) {
            throw new UserInformException("This invoice is already Exist!");
        }
        var patientTest = InvoiceTransform.toPatientTest(invoiceDto);
        var patientTestFromDb = patientTestRepository.save(patientTest);

        PrescriptionDto prescriptionDto = opdSupport.getPatientTestInfo(PrescriptionSearchDto.builder()
                .id(patientTestFromDb.getPrescriptionId())
                .build());

        List<PatientTestDetail> patientTestDetailList = InvoiceTransform.toPatientTestDetailList(
                invoiceDto, invoiceDto.getInvoiceDetailDtoList(), patientTestFromDb, PathologyStatusEnum.PENDING);

        if (Objects.nonNull(prescriptionDto)) {
            patientTestDetailList.forEach(patientTestDetail -> {
                patientTestDetail.setDoctorName(prescriptionDto.getPrescribedByName());
                patientTestDetail.setDoctorId(prescriptionDto.getPrescribedById());
            });
        }

        List<PatientTestDetail> patientTestDetailListFromDb = patientTestDetailRepository.saveAll(patientTestDetailList);
        return null;
    }

    @Transactional
    public PatientTestDto save(PatientTestDto patientTestDto) throws DuplicateMemberException {
        Optional<PatientTest> optionalPatientTest = patientTestRepository.findByInvoiceNcId(patientTestDto.getInvoiceNcId());
        if (optionalPatientTest.isPresent()) {
            throw new DuplicateMemberException("This invoice is already Exist!");
        }
        PatientTest patientTest = billingSupport.getPatientTestInfo(patientTestDto.getInvoiceId());
        patientTest = patientTestRepository.save(patientTest);
        String patientTestId = patientTest.getId();
        patientTest.getPatientTestDetailList().forEach(patientTestDetail -> {
            patientTestDetail.setPatientTest(new PatientTest().setId(patientTestId));
            patientTestDetail.setCanceled(false);
        });
        patientTestDetailRepository.saveAll(patientTest.getPatientTestDetailList());
        return PatientTestTransformService.toPatientTestDto(patientTest, new PatientTestDto());
    }

    public PatientTestDto update(PatientTestDto patientTestDto) {
        return null;
    }

    public void delete(String id) {
        patientTestRepository.deleteById(id);
    }

    public PatientTestDto getById(String id) {
        if (StringUtils.isBlank(id)) {
            throw new UserInformException(String.format("patientId cannot be empty [%s]", id));
        }
        PatientTest patientTest = patientTestRepository.findById(id).orElseThrow();
        var patientTestDto = new PatientTestDto();
        BeanUtils.copyProperties(patientTest, patientTestDto);
        return patientTestDto;
    }

    public PatientTestDto getByTestDetailId(String patientTestDetailId) {
        PatientTestDetail patientTestDetail = patientTestDetailRepository.findById(patientTestDetailId)
                .orElseThrow(() -> new co.egen.somch.lis.exception.NotFoundException("test detail", "id", patientTestDetailId));

        if (StringUtils.isBlank(patientTestDetail.getPatientTestId())) {
            throw new UserInformException(String.format("patientId cannot be empty [%s]", patientTestDetail.getPatientTestId()));
        }
        PatientTest patientTest = patientTestRepository.findById(patientTestDetail.getPatientTestId())
                .orElseThrow(() -> new co.egen.somch.lis.exception.NotFoundException("patientTest", "id", patientTestDetailId));
        var patientTestDto = new PatientTestDto();
        BeanUtils.copyProperties(patientTest, patientTestDto);
        patientTestDto.setAge(Utils.getAge(patientTestDto.getDob()));
        return patientTestDto;
    }

    public PatientTestDto searchPatientTest(PatientTestDto patientTestDto) {
        Predicate predicate = PatientTestPredicate.searchPatientTest(patientTestDto);
        var patientTestDto1 = new PatientTestDto();
        PatientTest patientTestFromDb = patientTestRepository.findOne(predicate)
                .orElseThrow(() -> new UserInformException("No patient test found"));
        BeanUtils.copyProperties(patientTestFromDb, patientTestDto1);
        if (Objects.nonNull(patientTestFromDb.getDob())) {
            patientTestDto1.setAge(Utils.getAge(patientTestFromDb.getDob()));
        }
        return patientTestDto1;
    }

    public List<PatientTestDetailForResultProjection> searchPatientTestForTestResult(String patientTestId, String testItemId) {
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QTestReferenceValue qTestReferenceValue = QTestReferenceValue.testReferenceValue;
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
                .leftJoin(qTestItemAttribute.testReferenceValueList, qTestReferenceValue)
                .where(booleanBuilder)
                .orderBy(qTestItemAttribute.attributeSerialNo.asc());
        //todo one entity prop then other entity prop , entity
        List<PatientTestDetailForResultProjection> patientTestDetailForResultProjections =
                patientTestJPAQuery.select(new QPatientTestDetailForResultProjection(
                        qPatientTest.id,
                        qTestItemAttribute.id,
                        qPatientTest.invoiceId,
                        qPatientTestDetail.invoiceDetailId,
                        qPatientTestDetail.testItemId,
                        qTestItemAttribute.attributeGroupSerialNo,
                        qTestItemAttribute.testItemAttributeGroupId,
                        qTestItemAttribute.attributeName,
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
                        qTestItemAttribute.showInd,
                        qTestReferenceValue.gender,
                        qTestItemAttribute.attributeSerialNo,
                        qTestItemAttributeGroup.attributeGroupName
                )).fetch();

        return patientTestDetailForResultProjections;
    }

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
        booleanBuilder.and(qTestItem.testSampleId.eq(pathologyReportRequestDto.getSampleId()));
        booleanBuilder.and(qTestItem.testTemplateId.eq(pathologyReportRequestDto.getTestTemplateId()));
        booleanBuilder.and(qTestItem.reportGroup.eq(pathologyReportRequestDto.getReportGroup()));
        booleanBuilder.and(qPatientTestResult.showInd.eq(true));
        booleanBuilder.and(qPatientTestResult.result.isNotNull());

        final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);

        patientTestJPAQuery.from(qPatientTest)
                .join(qPatientTest.patientTestDetailList, qPatientTestDetail)
                .join(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qTestItem.patientTestResultList, qPatientTestResult).on(qPatientTestDetail.id.eq(qPatientTestResult.patientTestDetailId))
                .leftJoin(qTestItem.testSample, qTestSample)
                .leftJoin(qPatientTestResult.testItemAttributeGroup, qTestItemAttributeGroup)
                .where(booleanBuilder)
                .orderBy(qTestItem.name.asc())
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
                                Objects.nonNull(qTestItem) ? qTestItem.name : null,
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
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.doctorName : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.id : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.printedCount : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.wardId : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.wardName : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.bedId : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.bedName : null

                        )).fetch();

            /*return patientTestResultProjections.stream().map(patientTestResultProjection ->
                            patientTestResultProjection.setAge(Utils.getAge(patientTestResultProjection.getDob().toLocalDate())))
                    .collect(Collectors.toList());*/
        return patientTestResultProjectionTwos;
    }

    public List<PatientTestResultProjectionTwo> getPatientTestForReportByUUID(PathologyReportRequestDto pathologyReportRequestDto) {
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
        final QTestSample qTestSample = QTestSample.testSample;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTestDetail.reportNcId.eq(pathologyReportRequestDto.getReportNcId()));
        booleanBuilder.and(qTestItem.reportGroup.eq(pathologyReportRequestDto.getReportGroup()));
        booleanBuilder.and(qPatientTestResult.showInd.eq(true));
        booleanBuilder.and(qPatientTestResult.result.isNotNull());
        final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);
        patientTestJPAQuery.from(qPatientTest)
                .join(qPatientTest.patientTestDetailList, qPatientTestDetail)
                .join(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qTestItem.patientTestResultList, qPatientTestResult).on(qPatientTestDetail.id.eq(qPatientTestResult.patientTestDetailId))
                .leftJoin(qTestItem.testSample, qTestSample)
                .leftJoin(qPatientTestResult.testItemAttributeGroup, qTestItemAttributeGroup)
                .where(booleanBuilder)
                .orderBy(qTestItem.serialNo.asc())
                .orderBy(qPatientTestResult.attributeSerialNo.asc());
      /*.orderBy(qTestItem.name.asc())
      .orderBy(qTestItemAttributeGroup.attributeGroupName.asc())
      .orderBy(qTestItemAttributeGroup.attributeGroupSerialNo.asc());*/
        List<PatientTestResultProjectionTwo> patientTestResultProjectionTwos =
                patientTestJPAQuery.select(
                        new QPatientTestResultProjectionTwo(
                                Objects.nonNull(qTestItem) ? qTestItem.name : null,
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
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.doctorName : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.id : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.printedCount : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.wardId : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.wardName : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.bedId : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.bedName : null

                        )).fetch();

            /*return patientTestResultProjections.stream().map(patientTestResultProjection ->
                            patientTestResultProjection.setAge(Utils.getAge(patientTestResultProjection.getDob().toLocalDate())))
                    .collect(Collectors.toList());*/
        return patientTestResultProjectionTwos;
    }

    public List<PatientTestResultProjectionTwo> getPatientTestByReportByUUIDForMicrobiology(PathologyReportRequestDto pathologyReportRequestDto) {
        final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        final QPatientTest qPatientTest = QPatientTest.patientTest;
        final QTestItem qTestItem = QTestItem.testItem;
        final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
        final QTestSample qTestSample = QTestSample.testSample;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTestDetail.reportNcId.eq(pathologyReportRequestDto.getReportNcId()));
        booleanBuilder.and(qTestItem.reportGroup.eq(pathologyReportRequestDto.getReportGroup()));
        booleanBuilder.and(qPatientTestResult.showInd.eq(true));
        final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);
        patientTestJPAQuery.from(qPatientTest)
                .join(qPatientTest.patientTestDetailList, qPatientTestDetail)
                .join(qPatientTestDetail.testItem, qTestItem)
                .leftJoin(qTestItem.patientTestResultList, qPatientTestResult).on(qPatientTestDetail.id.eq(qPatientTestResult.patientTestDetailId))
                .leftJoin(qTestItem.testSample, qTestSample)
                .leftJoin(qPatientTestResult.testItemAttributeGroup, qTestItemAttributeGroup)
                .where(booleanBuilder)
                .orderBy(qPatientTestResult.attributeName.asc());

        List<PatientTestResultProjectionTwo> patientTestResultProjectionTwos =
                patientTestJPAQuery.select(
                        new QPatientTestResultProjectionTwo(
                                Objects.nonNull(qTestItem) ? qTestItem.name : null,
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
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.doctorName : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.id : null,
                                Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.printedCount : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.wardId : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.wardName : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.bedId : null,
                                Objects.nonNull(qPatientTest) ? qPatientTest.bedName : null
                        )).fetch();
        return patientTestResultProjectionTwos;
    }

    public void generatingPatientReportNcId(String patientTestId, List<String> collectedPatientTestDetailsIds) {

        //todo do not use TestUUIDGenerateHelperProjection, use PatientTestDetail list
        QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
        QTestItem qTestItem = QTestItem.testItem;
        final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qPatientTestDetail.id.in(collectedPatientTestDetailsIds));
        booleanBuilder.and(qPatientTestDetail.patientTestId.eq(patientTestId));

        var patientTestDetailList = query.from(qPatientTestDetail)
                .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
                .where(booleanBuilder)
                .fetch();

        var groupOnePatientTestDetails = patientTestDetailList.stream()
                .filter(patientTestDetail -> null != patientTestDetail.getTestItem().getReportGroup()
                        && patientTestDetail.getTestItem().getReportGroup().equals(true))
                .collect(Collectors.toList());

        var groupZeroPatientTestDetailsIds = patientTestDetailList.stream()
                .filter(patientTestDetail -> patientTestDetail.getTestItem().getReportGroup() == null
                        || patientTestDetail.getTestItem().getReportGroup().equals(false))
                .map(PatientTestDetail::getId)
                .collect(Collectors.toList());

        List<PatientTestDetail> uniquePatientTestDetails = getUniquePatientTestDetailWithTestItem(groupOnePatientTestDetails);

        for (var patientTestDetail : uniquePatientTestDetails) {
            List<String> ids = new ArrayList<>();
            String ncId = StringUtils.EMPTY;
            for (PatientTestDetail patientTestDetail1 : groupOnePatientTestDetails) {
                if (patientTestDetail.getDepartmentId().equalsIgnoreCase(patientTestDetail1.getDepartmentId()) &&
                        patientTestDetail.getTestItem().getTestTemplateId().equalsIgnoreCase(patientTestDetail1.getTestItem().getTestTemplateId()) &&
                        patientTestDetail.getTestItem().getTestSampleId().equalsIgnoreCase(patientTestDetail1.getTestItem().getTestSampleId()) &&
                        patientTestDetail.getPatientTestId().equalsIgnoreCase(patientTestDetail1.getPatientTestId()) &&
                        patientTestDetail.getTestItem().getReportGroup().equals(patientTestDetail1.getTestItem().getReportGroup()) &&
                        patientTestDetail.getTestItem().getReportTemplateEnumKey().equals(patientTestDetail1.getTestItem().getReportTemplateEnumKey())) {
                    if (StringUtils.isNotBlank(ncId) && StringUtils.isNotBlank(patientTestDetail1.getReportNcId())) {
                        ncId = patientTestDetail1.getReportNcId();
                    } else if (StringUtils.isBlank(ncId)) {
                        ncId = reportIdGenerator();
                    }
                    ids.add(patientTestDetail1.getId());
                }
            }
            if (ids.size() > 0) {
                List<PatientTestDetail> patientTestDetails = listOfIdWisePatientTestDetail(ids);
                String finalUuid = ncId;
                patientTestDetails.forEach(patientTestDetail2 -> {
                    patientTestDetail2.setReportNcId(finalUuid);
                });
                if (patientTestDetails.size() > 0)
                    patientTestDetailRepository.saveAll(patientTestDetails);
            }
        }
        if (groupZeroPatientTestDetailsIds.size() > 0) {
            List<PatientTestDetail> patientTestDetailList1 = listOfIdWisePatientTestDetail(groupZeroPatientTestDetailsIds);
            if (patientTestDetailList1.size() > 0) {
                patientTestDetailList1.forEach(patientTestDetail -> {
                    patientTestDetail.setReportNcId(reportIdGenerator());
                });
                patientTestDetailRepository.saveAll(patientTestDetailList1);
            }
        }
    }

    public List<PatientTestDetail> getUniquePatientTestDetailWithTestItem(List<PatientTestDetail> patientTestDetailList) {
        final Map<List<?>, Boolean> chm = new ConcurrentHashMap<>();
        List<PatientTestDetail> uniquePatientTestDetailList = patientTestDetailList.stream()
                .filter(e -> predicate(e, chm))
                .collect(Collectors.toList());

        uniquePatientTestDetailList.forEach(e -> System.out.println(e.getDepartmentId() + " " + e.getTestItem().getTestSampleId()
                + " " + e.getTestItem().getSampleContainerId()));
        return uniquePatientTestDetailList;
    }

    private static boolean predicate(PatientTestDetail patientTestDetail, Map<List<?>, Boolean> chm) {
        if (Objects.isNull(patientTestDetail.getTestItem().getReportTemplateEnumKey())) {
            throw new UserInformException("ReportTemplate cannot be empty!");
        }
        if (Objects.isNull(patientTestDetail.getTestItem().getTestTemplateId())) {
            throw new UserInformException("TestTemplate cannot be empty!");
        }
        if (Objects.isNull(patientTestDetail.getTestItem().getDepartmentId())) {
            throw new UserInformException("Department cannot be empty!");
        }
        if (Objects.isNull(patientTestDetail.getTestItem().getReportGroup())) {
            throw new UserInformException("ReportGroup cannot be empty!");
        }
        if (Objects.isNull(patientTestDetail.getTestItem().getTestSampleId())) {
            throw new UserInformException("TestSample cannot be empty!");
        }
        return chm.putIfAbsent(List.of(patientTestDetail.getDepartmentId(), patientTestDetail.getTestItem().getTestTemplateId(),
                patientTestDetail.getTestItem().getReportGroup(), patientTestDetail.getTestItem().getTestSampleId(),
                patientTestDetail.getPatientTestId(), patientTestDetail.getTestItem().getReportTemplateEnumKey()), Boolean.TRUE) == null;
    }

  /*private static boolean predicate(PatientTestDetail patientTestDetail, final Map<List<?>, Boolean> chm) {
      try {
          var t1 = PropertyUtils.getSimpleProperty(patientTestDetail, "departmentId");
          var t2 =PropertyUtils.getSimpleProperty( PropertyUtils.getSimpleProperty(patientTestDetail, "testItem"),"testSampleId");
          var t3 =PropertyUtils.getSimpleProperty( PropertyUtils.getSimpleProperty(patientTestDetail, "testItem"),"sampleContainerId");
          return chm.putIfAbsent(List.of(t1,t2,t3), Boolean.TRUE) == null;
      } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
          throw new RuntimeException(e);
      }
  }*/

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
        String reportNcId = "P" + "01" + year + month;
        var patientTestDetailDb = this.getFirstReportIdByReportNcId(reportNcId);
        String reportNcIdAuto;
        if (null != patientTestDetailDb) {
            reportNcIdAuto = reportNcId + StringUtil.joinerStringLastPartIncrement(patientTestDetailDb.getReportNcId(), 6, 1);
        } else {
            reportNcIdAuto = reportNcId + StringUtil.intToZeroAddedString(1, 6);
        }
        return reportNcIdAuto;
    }

    private PatientTestDetail getFirstReportIdByReportNcId(String barcodeValue) {
        synchronized (this) {
            final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
            final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

            return query.from(qPatientTestDetail)
                    .where(
                            qPatientTestDetail.reportNcId.startsWith(barcodeValue)
                    )
                    .orderBy(qPatientTestDetail.reportNcId.desc())
                    .fetchFirst();
        }
    }

    public List<String> cancelBilling(List<String> invoiceDetailIdList) {
        QPatientTestDetail ptd = QPatientTestDetail.patientTestDetail;
        BooleanBuilder bb = new BooleanBuilder();
        bb.and(ptd.invoiceDetailId.in(invoiceDetailIdList));
        BooleanBuilder bb1 = new BooleanBuilder();
        bb1.or(ptd.status.eq(PathologyStatusEnum.PENDING));
        bb1.or(ptd.status.eq(PathologyStatusEnum.SAMPLE_COLLECTION));
        bb1.or(ptd.status.eq(PathologyStatusEnum.SAMPLE_RECEIVED));
        bb.and(bb1);
        var patientTestDetailIterable = patientTestDetailRepository.findAll(bb);
        patientTestDetailIterable.forEach(patientTestDetail -> patientTestDetail
                .setCanceled(true)
                .setStatus(PathologyStatusEnum.CANCELED)
                .setCanceledBy(currentEmployeeProvider.getCurrentEmployee().getId())
                .setCanceledAt(LocalDateTime.now()));
        var patientTestDetailList = patientTestDetailRepository.saveAll(patientTestDetailIterable);
        return patientTestDetailList.stream().map(PatientTestDetail::getInvoiceDetailId).collect(Collectors.toList());
    }

    public List<PatientTestDetailForResultProjection> testAttributeListByReportNcId(String reportNcId) {
        // A ki vai
        Predicate predicate = PatientTestDetailPredicate.getPatientTestDetailByUUID(reportNcId);
        Iterable<PatientTestDetail> patientTestDetailList = patientTestDetailRepository.findAll(predicate);
        //todo fetch data by one query and save data by one query
        List<PatientTestDetailForResultProjection> patientTestDetailForResultProjections = new ArrayList<>();
        for (PatientTestDetail patientTestDetail : patientTestDetailList) {
            patientTestDetailForResultProjections.addAll(
                    searchPatientTestForTestResult(patientTestDetail.getPatientTestId(), patientTestDetail.getTestItemId()));
        }
        return patientTestDetailForResultProjections;

    }
}
