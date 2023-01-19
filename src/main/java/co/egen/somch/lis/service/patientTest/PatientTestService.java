package co.egen.somch.lis.service.patientTest;

import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.QPatientTest;
import co.egen.somch.lis.entity.QPatientTestDetail;
import co.egen.somch.lis.entity.QPatientTestResult;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.QTestItemAttribute;
import co.egen.somch.lis.entity.QTestItemAttributeGroup;
import co.egen.somch.lis.entity.QTestReferenceValue;
import co.egen.somch.lis.entity.QTestSample;
import co.egen.somch.lis.enums.PathologyStatusEnum;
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
  private final CurrentEmployeeProvider currentEmployeeProvider;

  @Transactional
  public PatientTestDto saveWithDetailByInvoice(InvoiceDto invoiceDto) {

    Optional<PatientTest> optionalPatientTest = patientTestRepository.findByInvoiceNcIdAndInvoiceId(
      invoiceDto.getInvoiceNcId(), invoiceDto.getId());
    if (optionalPatientTest.isPresent()) {
      throw new UserInformException("This invoice is already Exist!");
    }
    var patientTest = InvoiceTransform.toPatientTest(invoiceDto);
    var patientTestFromDb = patientTestRepository.save(patientTest);
    List<PatientTestDetail> patientTestDetailList = InvoiceTransform.toPatientTestDetailList(
      invoiceDto, invoiceDto.getInvoiceDetailDtoList(), patientTestFromDb, PathologyStatusEnum.PENDING);

    patientTestDetailList.forEach(e-> System.out.println(e.getDepartmentId()+e.getDepartmentName()));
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
      throw new NotFoundException(String.format("patientId cannot be empty [%s]", id));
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
      throw new NotFoundException(String.format("patientId cannot be empty [%s]", patientTestDetail.getPatientTestId()));
    }
    PatientTest patientTest = patientTestRepository.findById(patientTestDetail.getPatientTestId())
      .orElseThrow(() -> new co.egen.somch.lis.exception.NotFoundException("patientTest", "id", patientTestDetailId));
    var patientTestDto = new PatientTestDto();
    BeanUtils.copyProperties(patientTest, patientTestDto);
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
      .where(booleanBuilder);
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
          Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.id : null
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
      .orderBy(qTestItem.name.asc())
      .orderBy(qTestItemAttributeGroup.attributeGroupName.asc())
      .orderBy(qTestItemAttributeGroup.attributeGroupSerialNo.asc());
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
          Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.id : null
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
      .orderBy(qTestItem.name.asc())
      .orderBy(qTestItemAttributeGroup.attributeGroupName.asc())
      .orderBy(qTestItemAttributeGroup.attributeGroupSerialNo.asc());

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
          Objects.nonNull(qPatientTestDetail) ? qPatientTestDetail.id : null
        )).fetch();
    return patientTestResultProjectionTwos;
  }

  public void generatingUUIDForSameDepartmentReports(String patientTestId) {

    QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    QTestItem qTestItem = QTestItem.testItem;
    final JPAQuery<PatientTest> patientTestJPAQuery = new JPAQuery<>(entityManager);

    //todo do not use TestUUIDGenerateHelperProjection, use PatientTestDetail list
    patientTestJPAQuery.from(qPatientTestDetail)
      .leftJoin(qPatientTestDetail.testItem, qTestItem)
      .where(qPatientTestDetail.patientTestId.eq(patientTestId));
    List<TestUUIDGenerateHelperProjection> testUUIDGenerateHelperProjections =
      patientTestJPAQuery.select(new QTestUUIDGenerateHelperProjection(
        qPatientTestDetail.id,
        qPatientTestDetail.departmentId,
        qPatientTestDetail.patientTestId,
        qPatientTestDetail.reportNcId,
        qTestItem.id,
        qTestItem.testSampleId,
        qTestItem.reportGroup,
        qTestItem.testTemplateId
      )).fetch();
    var groupOnePatientTestDetails = testUUIDGenerateHelperProjections.stream()
      .filter(testUUIDGenerateHelperProjection -> null != testUUIDGenerateHelperProjection.getTestItemReportGroup()
        && testUUIDGenerateHelperProjection.getTestItemReportGroup().equals(true))
      .collect(Collectors.toList());
    var groupZeroPatientTestDetailsIds = testUUIDGenerateHelperProjections.stream()
      .filter(testUUIDGenerateHelperProjection -> testUUIDGenerateHelperProjection.getTestItemReportGroup() == null
        || testUUIDGenerateHelperProjection.getTestItemReportGroup().equals(false))
      .map(TestUUIDGenerateHelperProjection::getPatientTestDetailId)
      .collect(Collectors.toList());

    var uniquePatientTestResult = groupOnePatientTestDetails.stream()
      .filter(Utils.distinctByKeys(TestUUIDGenerateHelperProjection::getPatientTestDetailDepartmentId, TestUUIDGenerateHelperProjection::getTestItemTestTemplateId,
        TestUUIDGenerateHelperProjection::getTestItemReportGroup, TestUUIDGenerateHelperProjection::getTestItemSampleId,
        TestUUIDGenerateHelperProjection::getPatientTestDetailId, TestUUIDGenerateHelperProjection::getTestItemTestTemplateId))
      .collect(Collectors.toList());

    for (var testUUIDGenerateHelperProjection : uniquePatientTestResult) {
      List<String> ids = new ArrayList<>();
      String uuid = StringUtils.EMPTY;
      for (TestUUIDGenerateHelperProjection testUUIDGenerateHelperProjection1 : groupOnePatientTestDetails) {
        if (testUUIDGenerateHelperProjection.getPatientTestDetailDepartmentId().equalsIgnoreCase(testUUIDGenerateHelperProjection1.getPatientTestDetailDepartmentId()) &&
          testUUIDGenerateHelperProjection.getTestItemTestTemplateId().equalsIgnoreCase(testUUIDGenerateHelperProjection1.getTestItemTestTemplateId()) &&
          testUUIDGenerateHelperProjection.getTestItemSampleId().equalsIgnoreCase(testUUIDGenerateHelperProjection1.getTestItemSampleId()) &&
          testUUIDGenerateHelperProjection.getPatientTestDetailId().equalsIgnoreCase(testUUIDGenerateHelperProjection1.getPatientTestDetailId()) &&
          testUUIDGenerateHelperProjection.getTestItemReportGroup().equals(testUUIDGenerateHelperProjection1.getTestItemReportGroup()) &&
          testUUIDGenerateHelperProjection.getTestItemTestTemplateId().equals(testUUIDGenerateHelperProjection1.getTestItemTestTemplateId())) {
          if (StringUtils.isNotBlank(uuid) && StringUtils.isNotBlank(testUUIDGenerateHelperProjection1.getPatientTestDetailReportNcId())) {
            uuid = testUUIDGenerateHelperProjection1.getPatientTestDetailReportNcId();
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
          patientTestDetail.setReportNcId(finalUuid);
        });
        if (patientTestDetails.size() > 0)
          patientTestDetailRepository.saveAll(patientTestDetails);
      }
    }
    if (groupZeroPatientTestDetailsIds.size() > 0) {
      List<PatientTestDetail> patientTestDetailList = listOfIdWisePatientTestDetail(groupZeroPatientTestDetailsIds);
      if (patientTestDetailList.size() > 0) {
        patientTestDetailList.forEach(patientTestDetail -> {
          patientTestDetail.setReportNcId(reportIdGenerator());
        });
        patientTestDetailRepository.saveAll(patientTestDetailList);
      }
    }
  }

  public List<PatientTestDetail> getUniquePatientTestDetailWithTestItem(){
    QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    QTestItem qTestItem = QTestItem.testItem;
    final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
    var patientTestDetailList = query.from(qPatientTestDetail)
      .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
      .fetch();
    final Map<List<?>, Boolean> chm = new ConcurrentHashMap<>();
    List<PatientTestDetail> uniquePatientTestDetailList = patientTestDetailList.stream()
      .filter(e-> predicate(e, chm))
      .collect(Collectors.toList());
    uniquePatientTestDetailList.forEach(e-> System.out.println(e.getDepartmentId() + " "+e.getTestItem().getTestSampleId()
      + " "+e.getTestItem().getSampleContainerId()));
    return patientTestDetailList;
  }

  private static boolean predicate(PatientTestDetail patientTestDetail, Map<List<?>, Boolean> chm) {
    return chm.putIfAbsent(List.of(patientTestDetail.getDepartmentId(), patientTestDetail.getTestItem().getTestSampleId(),
      patientTestDetail.getTestItem().getSampleContainerId()), Boolean.TRUE) == null;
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
      .setCanceledBy(currentEmployeeProvider.getCurrentEmployee().getId())
      .setCanceledAt(LocalDateTime.now()));
    var patientTestDetailList = patientTestDetailRepository.saveAll(patientTestDetailIterable);
    return patientTestDetailList.stream().map(PatientTestDetail::getInvoiceDetailId).collect(Collectors.toList());
  }

  public List<PatientTestDetailForResultProjection> testAttributeListByReportNcId(String reportNcId) {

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
