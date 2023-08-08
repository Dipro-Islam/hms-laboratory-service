package co.egen.somch.lis.service.patientTestResult;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.enums.registration_service.ReportResourceEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.lis.controller.requestDto.AnalyzerTestResultDto;
import co.egen.somch.lis.dto.*;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.enums.ReportTemplateEnum;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.projection.*;
import co.egen.somch.lis.proxy.support.BillingSupport;
import co.egen.somch.lis.proxy.support.RegistrationSupport;
import co.egen.somch.lis.repository.PatientTestDetailRepository;
import co.egen.somch.lis.repository.PatientTestResultRepository;
import co.egen.somch.lis.repository.TestItemAttributeGroupRepository;
import co.egen.somch.lis.repository.TestItemRepository;
import co.egen.somch.lis.request_dto.PathologyReportRequestDto;
import co.egen.somch.lis.request_dto.PathologyReportRequestPatientTestDetailIdDto;
import co.egen.somch.lis.service.MicrobiologyResult.MicrobiologyResultService;
import co.egen.somch.lis.service.patientTest.PatientTestService;
import co.egen.somch.lis.service.patientTestDetail.PatientTestDetailService;
import co.egen.somch.lis.service.predicate.PatientTestDetailPredicate;
import co.egen.somch.lis.service.reportResourceService.ReportResourceService;
import co.egen.somch.lis.service.testTemplateSetup.TestTemplateSetupService;
import co.egen.somch.lis.service.transform.PatientTestDetailTransformService;
import co.egen.somch.lis.service.transform.PatientTestResultTransformService;
import co.egen.somch.lis.utils.Constants;
import co.egen.somch.lis.utils.Utils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

import static co.egen.somch.lis.service.transform.PatientTestDetailTransformService.toPatientTestDetailDto;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientTestResultService {

  private final PatientTestResultRepository patientTestResultRepository;
  private final EntityManager entityManager;
  private final PatientTestService patientTestService;
  private final PatientTestDetailService patientTestDetailService;
  private final TestTemplateSetupService testTemplateSetupService;
  private final PatientTestDetailRepository patientTestDetailRepository;
  private final RegistrationSupport registrationSupport;
  private final MicrobiologyResultService microbiologyResultService;
  private final TestItemRepository testItemRepository;
  private final ReportResourceService reportResourceService;
  private final BillingSupport billingSupport;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  private final TestItemAttributeGroupRepository testItemAttributeGroupRepository;

  public PatientTestResultDto savePatientTestResult(PatientTestResultDto patientTestResultDto) {
    PatientTestResult testItemAttributeGroup = PatientTestResultTransformService
        .toPatientTestResult(new PatientTestResult(), patientTestResultDto);
    return PatientTestResultTransformService.toPatientTestResultDto(patientTestResultRepository
        .save(testItemAttributeGroup), new PatientTestResultDto());
  }

  public PatientTestResultDto updatePatientTestResult(PatientTestResultDto testItemAttributeGroupDto) {
    PatientTestResult testItemAttributeGroup = PatientTestResultTransformService.toPatientTestResult(
        new PatientTestResult(), testItemAttributeGroupDto);
    return PatientTestResultTransformService.toPatientTestResultDto(patientTestResultRepository
        .save(testItemAttributeGroup), new PatientTestResultDto());
  }

  public PatientTestResultDto getPatientTestResult(String id) {
    return PatientTestResultTransformService.toPatientTestResultDto(
        patientTestResultRepository.findById(id).orElseThrow(() -> new NotFoundException("Test Sample", "id", id)),
        new PatientTestResultDto());
  }

  public List<PatientTestResultDto> getAllPatientTestResultDetail() {
    List<PatientTestResultDto> patientTestResultRepositoryArrayList = new ArrayList<>();
    return PatientTestResultTransformService.toPatientTestResultDtoList(
        patientTestResultRepository.findAll(), patientTestResultRepositoryArrayList);
  }

  public List<PatientTestResultEntryProjection> getAllPatientTestResultDetail(ResultEntryFetchDto resultEntryFetchDto) {
    final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
    final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
    final QTestItem qTestItem = QTestItem.testItem;
    BooleanBuilder booleanBuilder = new BooleanBuilder();
    booleanBuilder.and(qTestItem.departmentId.eq(resultEntryFetchDto.getDepartmentId()));
    booleanBuilder.and(qTestItem.reportGroup.eq(resultEntryFetchDto.getReportGroup()));
    booleanBuilder.and(qPatientTestResult.patientTestDetail.reportNcId.eq(resultEntryFetchDto.getReportNcId()));
    final JPAQuery<PatientTestResult> patientTestResultJPAQuery = new JPAQuery<>(entityManager);
    patientTestResultJPAQuery.from(qPatientTestResult)
        .leftJoin(qTestItemAttributeGroup).on(qPatientTestResult.testItemAttributeGroupId.eq(qTestItemAttributeGroup.id))
        .leftJoin(qTestItem).on(qPatientTestResult.testItemId.eq(qTestItem.id))
        .where(booleanBuilder);

    return patientTestResultJPAQuery.select(new QPatientTestResultEntryProjection(
        qPatientTestResult.id,
        qTestItemAttributeGroup.attributeGroupName,
        qPatientTestResult.attributeName,
        qPatientTestResult.unit,
        qPatientTestResult.normalRange,
        qPatientTestResult.result,
        qPatientTestResult.result1,
        qPatientTestResult.result2,
        qPatientTestResult.result3,
        qPatientTestResult.showInd,
        qTestItem.name,
        qTestItem.id,
        qPatientTestResult.patientTestDetailId
    )).fetch();
  }

  public List<PatientTestResultEntryProjection> getAllPatientTestResultDetailMicrobiology(ResultEntryFetchDto resultEntryFetchDto) {
    final QPatientTestResult qPatientTestResult = QPatientTestResult.patientTestResult;
    final QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
    final QTestItem qTestItem = QTestItem.testItem;
    BooleanBuilder booleanBuilder = new BooleanBuilder();
    booleanBuilder.and(qPatientTestResult.patientTestDetail.id.eq(resultEntryFetchDto.getPatientTestDetailId()));
    final JPAQuery<PatientTestResult> patientTestResultJPAQuery = new JPAQuery<>(entityManager);
    patientTestResultJPAQuery.from(qPatientTestResult)
        .leftJoin(qTestItemAttributeGroup).on(qPatientTestResult.testItemAttributeGroupId.eq(qTestItemAttributeGroup.id))
        .leftJoin(qTestItem).on(qPatientTestResult.testItemId.eq(qTestItem.id))
        .where(booleanBuilder);
    return patientTestResultJPAQuery.select(new QPatientTestResultEntryProjection(
        qPatientTestResult.id,
        qTestItemAttributeGroup.attributeGroupName,
        qPatientTestResult.attributeName,
        qPatientTestResult.unit,
        qPatientTestResult.normalRange,
        qPatientTestResult.result,
        qPatientTestResult.result1,
        qPatientTestResult.result2,
        qPatientTestResult.result3,
        qPatientTestResult.showInd,
        qTestItem.name,
        qTestItem.id,
        qPatientTestResult.patientTestDetailId
    )).fetch();
  }

  //todo check transactional , uniqueness , get multiple and save multiple at once
  public void patientTestDetailStatusUpdate(PatientTestResultUpdateStatusDto patientTestResultUpdateStatusDto) {
    List<PatientTestDetail> patientTestDetailList = new ArrayList<>();
    log.info("Request to update patientTestDetailStatusUpdate");

    final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    final QTestItem qTestItem = QTestItem.testItem;
    final JPAQuery<PatientTestDetail> patientTestDetailJPAQuery = new JPAQuery<>(entityManager);

    BooleanBuilder booleanBuilder = new BooleanBuilder();
    booleanBuilder.and(qPatientTestDetail.departmentId.eq(patientTestResultUpdateStatusDto.getDepartmentId()));
    booleanBuilder.and(qPatientTestDetail.reportNcId.eq(patientTestResultUpdateStatusDto.getReportNcId()));
    booleanBuilder.and(qTestItem.reportGroup.eq(patientTestResultUpdateStatusDto.getReportGroup()));

    var patientTestDetails = patientTestDetailJPAQuery.from(qPatientTestDetail)
        .leftJoin(qTestItem).on(qPatientTestDetail.testItemId.eq(qTestItem.id))
        .where(booleanBuilder)
        .fetch();

    List<PatientTestDetail> distinctPatientTestDetailsList = patientTestDetails.stream().filter(
        Utils.distinctByKeys(PatientTestDetail::getId)).collect(Collectors.toList());

    List<PatientTestDetail> finalPatientTestDetailList = patientTestDetailList;
    distinctPatientTestDetailsList.forEach(patientTestDetail -> {
      finalPatientTestDetailList.add(updatePatientTestDetailStatus(patientTestResultUpdateStatusDto.setPatientTestDetailId(patientTestDetail.getId())));
    });
    patientTestDetailList = patientTestDetailRepository.saveAll(finalPatientTestDetailList);
    if (!billingSupport.performedBillItems(patientTestDetailList.stream()
        .map(PatientTestDetail::getInvoiceDetailId).collect(Collectors.toList()))) {
      throw new UserInformException("Billing perform throw exception!");
    }
  }

  private PatientTestDetail updatePatientTestDetailStatus(PatientTestResultUpdateStatusDto patientTestResultUpdateStatusDto) {
    log.info("Updating with patient test detail id : {} ", patientTestResultUpdateStatusDto.getPatientTestDetailId());
    PatientTestDetail patientTestDetail = patientTestDetailRepository.findById(patientTestResultUpdateStatusDto.getPatientTestDetailId())
        .orElseThrow(() -> new NotFoundException("Patient Test detail", "id", patientTestResultUpdateStatusDto.getPatientTestDetailId()));
    if (PathologyStatusEnum.RESULT_ENTRY.equals(patientTestResultUpdateStatusDto.getSampleCollectionStatus())) {
      log.info("Updating report status to RESULT ENTRY {}", patientTestResultUpdateStatusDto.getPatientTestDetailId());
      patientTestDetail.setPreparedAt(LocalDateTime.now());
      patientTestDetail.setPreparedBy(patientTestResultUpdateStatusDto.getPreparedByEmployeeId());
    } else if (PathologyStatusEnum.REPORT_VERIFIED.equals(patientTestResultUpdateStatusDto.getSampleCollectionStatus())) {
      log.info("Updating report status to REPORT_VERIFIED{}", patientTestResultUpdateStatusDto.getPatientTestDetailId());
      patientTestDetail.setVerifiedAt(LocalDateTime.now());
      patientTestDetail.setVerifiedBy(patientTestResultUpdateStatusDto.getVerifiedByEmployeeId());
    } else if (PathologyStatusEnum.REPORT_FINALIZED.equals(patientTestResultUpdateStatusDto.getSampleCollectionStatus())) {
      log.info("Updating report status to REPORT_FINALIZED{}", patientTestResultUpdateStatusDto.getPatientTestDetailId());
      patientTestDetail.setFinalizedAt(LocalDateTime.now());
      patientTestDetail.setFinalizedBy(patientTestResultUpdateStatusDto.getFinalizeByEmployeeId());
    } else if (PathologyStatusEnum.REPORT_PRINTED.equals(patientTestResultUpdateStatusDto.getSampleCollectionStatus())) {
      log.info("Updating report status to REPORT_PRINTED{}", patientTestResultUpdateStatusDto.getPatientTestDetailId());
      patientTestDetail.setPrintedAt(LocalDateTime.now());
      patientTestDetail.setFinalizedBy(patientTestResultUpdateStatusDto.getReportPrintByEmployeeId());
    } else if (PathologyStatusEnum.REPORT_RECEIVED.equals(patientTestResultUpdateStatusDto.getSampleCollectionStatus())) {
      log.info("Updating report status to REPORT_RECEIVED{}", patientTestResultUpdateStatusDto.getPatientTestDetailId());
      patientTestDetail.setReceivedAt(LocalDateTime.now());
      patientTestDetail.setFinalizedBy(patientTestResultUpdateStatusDto.getReceivedByEmployeeId());
    } else if (PathologyStatusEnum.REPORT_DELIVERED.equals(patientTestResultUpdateStatusDto.getSampleCollectionStatus())) {
      log.info("Updating report status to REPORT_DELIVERED{}", patientTestResultUpdateStatusDto.getPatientTestDetailId());
      patientTestDetail.setReportReceivedAt(LocalDateTime.now());
      patientTestDetail.setReportDeliveredBy(patientTestResultUpdateStatusDto.getReportDeliveredByEmployeeId());
    }
    log.info("Setting patient test detail status to " + patientTestResultUpdateStatusDto.getSampleCollectionStatus());
    return patientTestDetail.setStatus(patientTestResultUpdateStatusDto.getSampleCollectionStatus());
  }

  @Transactional
  public String reportStatusUpdateByReportNcId(ReportStatusUpdateDto reportStatusUpdateDto) {
    Predicate predicate = PatientTestDetailPredicate.getPatientTestDetailByUUID(reportStatusUpdateDto.getReportNcId());
    Iterable<PatientTestDetail> patientTestDetailList = patientTestDetailRepository.findAll(predicate);
    if (patientTestDetailList.iterator().hasNext()) {
      if (Objects.equals(patientTestDetailList.iterator().next().getStatus(), reportStatusUpdateDto.getSampleCollectionStatus())) {
        if (Objects.equals(patientTestDetailList.iterator().next().getStatus(), PathologyStatusEnum.REPORT_RECEIVED))
          return "Report Already Received";

        else if (Objects.equals(patientTestDetailList.iterator().next().getStatus(), PathologyStatusEnum.REPORT_DELIVERED))
          return "Report Already Delivered";
      }
      patientTestDetailList.forEach(patientTestDetail -> {
        updatePatientTestDetailStatus(PatientTestResultUpdateStatusDto.builder()
            .patientTestDetailId(patientTestDetail.getId())
            .sampleCollectionStatus(reportStatusUpdateDto.getSampleCollectionStatus()).build());
      });
      if (Objects.equals(patientTestDetailList.iterator().next().getStatus(), PathologyStatusEnum.REPORT_RECEIVED))
        return "Report Successfully Received";

      else if (Objects.equals(patientTestDetailList.iterator().next().getStatus(), PathologyStatusEnum.REPORT_DELIVERED))
        return "Report Successfully Delivered";
    }
    return "No report found with id " + reportStatusUpdateDto.getReportNcId();
  }

  @Transactional
  public PatientTestDetailDto reportStatusUpdateByPatientTestDetailId(String patientTestDetailId, String status) {
    final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
    PatientTestDetail patientTestDetail = null;

    patientTestDetail = query
        .from(qPatientTestDetail)
        .where(qPatientTestDetail.id.eq(patientTestDetailId))
        .fetchFirst();


    PatientTestDetail patientTestDetailFromDb = null;
    if (Objects.nonNull(patientTestDetail) && StringUtils.isNotEmpty(status)) {
      if (Objects.equals(status, PathologyStatusEnum.REPORT_FINALIZED.toString())) {
        patientTestDetail.setStatus(PathologyStatusEnum.REPORT_RECEIVED);
        patientTestDetail.setReportReceivedBy(currentEmployeeProvider.getCurrentEmployee().getId());
        patientTestDetail.setReportReceivedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
        patientTestDetail.setReportReceivedAt(LocalDateTime.now());
        patientTestDetailFromDb = patientTestDetailRepository.save(patientTestDetail);
      } else if (Objects.equals(status, PathologyStatusEnum.REPORT_RECEIVED.toString())) {
        patientTestDetail.setStatus(PathologyStatusEnum.REPORT_DELIVERED);
        patientTestDetail.setReportDeliveredBy(currentEmployeeProvider.getCurrentEmployee().getId());
        patientTestDetail.setReportDeliveredAt(LocalDateTime.now());
        patientTestDetail.setReportDeliveredByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
        patientTestDetailFromDb = patientTestDetailRepository.save(patientTestDetail);
      } else {
        throw new UserInformException("Unknown Laboratory Report Status.");
      }
    }

    PatientTestDetailDto patientTestDetailDto = toPatientTestDetailDto(patientTestDetailFromDb);
    return patientTestDetailDto;
  }

  @Transactional
  public List<PatientTestDetailDto> reportStatusUpdateByReportNcID(String reportNcId, String status) {
    final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
    List<PatientTestDetail> patientTestDetailList = new ArrayList<>();
    List<PatientTestDetailDto> patientTestDetailDtoList = new ArrayList<>();

    patientTestDetailList = query
        .from(qPatientTestDetail)
        .where(qPatientTestDetail.reportNcId.eq(reportNcId)).fetch();


    if (!CollectionUtils.isEmpty(patientTestDetailList)) {
      patientTestDetailList.stream().map(patientTestDetail -> {

        if (Objects.equals(status, PathologyStatusEnum.REPORT_FINALIZED.toString())) {
          patientTestDetail.setStatus(PathologyStatusEnum.REPORT_RECEIVED);
          patientTestDetail.setReportReceivedBy(currentEmployeeProvider.getCurrentEmployee().getId());
          patientTestDetail.setReportReceivedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
          patientTestDetail.setReportReceivedAt(LocalDateTime.now());
          patientTestDetailDtoList.add(toPatientTestDetailDto(patientTestDetailRepository.save(patientTestDetail)));
          return patientTestDetail;
        } else if (Objects.equals(status, PathologyStatusEnum.REPORT_RECEIVED.toString())) {
          patientTestDetail.setStatus(PathologyStatusEnum.REPORT_DELIVERED);
          patientTestDetail.setReportDeliveredBy(currentEmployeeProvider.getCurrentEmployee().getId());
          patientTestDetail.setReportDeliveredAt(LocalDateTime.now());
          patientTestDetail.setReportDeliveredByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
          patientTestDetailDtoList.add(toPatientTestDetailDto(patientTestDetailRepository.save(patientTestDetail)));
          return patientTestDetail;
        } else {
          throw new UserInformException("Unknown Laboratory Report Status.");
        }
      }).collect(Collectors.toList());
    }


    return patientTestDetailDtoList;
  }


  //todo not_working
  public PathologyReportRequestDto getPathologyReportRequestByPatientTestDetailId(
      PathologyReportRequestPatientTestDetailIdDto pathologyReportRequestPatientTestDetailIdDto) {
    final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    final QTestItem qTestItem = QTestItem.testItem;
    final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

    //todo no need projection, use entity
    var patientTestDetail =
        query.from(qPatientTestDetail)
            .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
            .where(qPatientTestDetail.id.eq(pathologyReportRequestPatientTestDetailIdDto.getPatientTestDetailId())).fetchOne();

    return PathologyReportRequestDto.builder()
        .reportNcId(patientTestDetail.getReportNcId())
        .patientTestId(patientTestDetail.getPatientTestId())
        .departmentId(patientTestDetail.getDepartmentId())
        .sampleId(patientTestDetail.getTestSampleId())
        .reportGroup(patientTestDetail.getTestItem().getReportGroup())
        .testTemplateId(patientTestDetail.getTestItem().getTestTemplateId())
        .islogo(pathologyReportRequestPatientTestDetailIdDto.isIslogo())
        .reportTemplateEnum(patientTestDetail.getTestItem().getReportTemplateEnumKey())
        .build();
  }

  public byte[] generateLaboratoryHematologyReport(PathologyReportRequestDto pathologyReportRequestDto) throws JRException {
    InputStream reportFile = this.getReportFile(pathologyReportRequestDto);
    if (Objects.isNull(reportFile)) {
      return new byte[0];
    }
    List<PatientTestResultProjectionTwo> patientTestResultProjectionTwos = new ArrayList<>();

    if (null == pathologyReportRequestDto.getReportTemplateEnum()) {
      throw new UserInformException("Report template cannot be empty!");
    }

    Map<String, Object> params = new HashMap<>();
    PatientTestReportDto patientTestReportDto = new PatientTestReportDto();
    PatientTestDetailDto patientTestDetailDto;
    MicrobiologyReportObjDto microbiologyReportObjDto = null;
    EmployeeDto finalizedByEmployeeDto = null;
    EmployeeDto verifiedByEmployeeDto = null;
    Boolean isDuplicate = false;

    final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    final QTestItem qTestItem = QTestItem.testItem;
    final QTestSample qTestSample = QTestSample.testSample;
    final JPAQuery<PatientTestDetail> patientTestDetailJPAQuery = new JPAQuery<>(entityManager);

    if (pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.MICROBIOLOGY)) {
      patientTestResultProjectionTwos =
          patientTestService.getPatientTestByReportByUUIDForMicrobiology(pathologyReportRequestDto);
      if (Objects.nonNull(patientTestResultProjectionTwos) && patientTestResultProjectionTwos.size() == 0) {

        var microPatientTestDetail = patientTestDetailJPAQuery.from(qPatientTestDetail)
            .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
            .leftJoin(qPatientTestDetail.testSample, qTestSample).fetchJoin()
            .where(qPatientTestDetail.reportNcId.eq(pathologyReportRequestDto.getReportNcId()))
            .fetchFirst();
        params.put("reportTitle", microPatientTestDetail.getDepartmentName().toUpperCase());
        patientTestReportDto = getPatientTestReportDto(patientTestReportDto, PatientTestDetailTransformService.toPatientTestDetailDto(microPatientTestDetail));
        patientTestReportDto.setDepartmentName(microPatientTestDetail.getDepartmentName());
        if (null != microPatientTestDetail.getTestSample()) {
          patientTestReportDto.setSampleName(microPatientTestDetail.getTestSample().getSampleName());
        }
        patientTestReportDto.setTestItemName(microPatientTestDetail.getTestItem().getName());

        if (pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.MICROBIOLOGY)) {
          microbiologyReportObjDto = microbiologyResultService.getMicrobiologyResultObjByPatientTestDetailId(
              microPatientTestDetail.getId());
          patientTestReportDto.setMicrobiologyResult(microbiologyReportObjDto);
          params.put("microbiologyResult", microbiologyReportObjDto);
          if (null != microPatientTestDetail.getPrintedCount() && microPatientTestDetail.getPrintedCount() > 1) {
            isDuplicate = true;
          }
        }

      } else {
        patientTestReportDto.setTestItemName(patientTestResultProjectionTwos.get(0).getTestItemName());
        if (patientTestResultProjectionTwos.get(0).getPrintCount() > 1) {
          isDuplicate = true;
        }
      }
    } else {
      Set<String> itemNameSet = new HashSet<>();
      patientTestResultProjectionTwos = patientTestService.getPatientTestForReportByUUID(pathologyReportRequestDto);
      patientTestResultProjectionTwos.forEach(patientTestResultProjectionTwo -> itemNameSet.add(patientTestResultProjectionTwo.getTestItemName()));
      String testItemsName = StringUtils.EMPTY;
      int i = 0;
      for (String item : itemNameSet) {
        if (i == itemNameSet.size() - 1) {
          testItemsName += item;
        } else {
          testItemsName += item + ", ";
        }
        i++;
      }
      patientTestReportDto.setTestItemName(testItemsName);
      patientTestResultProjectionTwos = getSingleAttributeItemEmpty(patientTestResultProjectionTwos);
      if ((null != patientTestResultProjectionTwos && patientTestResultProjectionTwos.size() > 0) && patientTestResultProjectionTwos.get(0).getPrintCount() > 1) {
        isDuplicate = true;
      }
    }
    if (null != patientTestResultProjectionTwos && patientTestResultProjectionTwos.size() > 0) {
      if (null != patientTestResultProjectionTwos.get(0).getFinalizedById()) {
        finalizedByEmployeeDto = registrationSupport.getEmployeeById(patientTestResultProjectionTwos.get(0).getFinalizedById());
      }
      if (null != patientTestResultProjectionTwos.get(0).getVerifiedById()) {
        verifiedByEmployeeDto = registrationSupport.getEmployeeById(patientTestResultProjectionTwos.get(0).getVerifiedById());
      }
    } else {
      var patientTestDetail = patientTestDetailJPAQuery.from(qPatientTestDetail)
          .leftJoin(qPatientTestDetail.testItem, qTestItem).fetchJoin()
          .leftJoin(qPatientTestDetail.testSample, qTestSample).fetchJoin()
          .where(qPatientTestDetail.reportNcId.eq(pathologyReportRequestDto.getReportNcId()))
          .fetchFirst();
      if (null != patientTestDetail.getFinalizedBy()) {
        finalizedByEmployeeDto = registrationSupport.getEmployeeById(patientTestDetail.getFinalizedBy());
      }
      if (null != patientTestDetail.getVerifiedBy()) {
        verifiedByEmployeeDto = registrationSupport.getEmployeeById(patientTestDetail.getVerifiedBy());
      }
    }


    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("somchGovtLogo", reportResourceService.getResource(ReportResourceEnum.GOVERNMENT_LOGO));
    params.put("somchHospitalLogo", reportResourceService.getResource(ReportResourceEnum.HOSPITAL_LOGO));

    params.put("patientTestResultProjections", patientTestResultProjectionTwos);
    PatientTestDto patientTestDto = patientTestService.getById(pathologyReportRequestDto.getPatientTestId());

    BeanUtils.copyProperties(patientTestDto, patientTestReportDto);

    if (null != patientTestDto.getDob())
      patientTestReportDto.setAge(Utils.getAge(patientTestReportDto.getDob()));
    if (patientTestResultProjectionTwos.size() > 0) {
      params.put("reportTitle", patientTestResultProjectionTwos.get(0).getDepartmentName().toUpperCase());
      patientTestDetailDto = patientTestDetailService.getByTestItemIdAndPatientTestId(
          patientTestResultProjectionTwos.get(0).getTestItemId(), pathologyReportRequestDto.getPatientTestId());
      if (pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.MICROBIOLOGY)) {
        microbiologyReportObjDto = microbiologyResultService.getMicrobiologyResultObjByPatientTestDetailId(
            patientTestDetailDto.getId());
        if (StringUtils.isNotBlank(microbiologyReportObjDto.organismUnitA))
          microbiologyReportObjDto.organismUnitA = this.organismUnitConvertToHtmlForPower(microbiologyReportObjDto.organismUnitA);
        if (StringUtils.isNotBlank(microbiologyReportObjDto.organismUnitB))
          microbiologyReportObjDto.organismUnitB = this.organismUnitConvertToHtmlForPower(microbiologyReportObjDto.organismUnitB);
        if (StringUtils.isNotBlank(microbiologyReportObjDto.organismUnitC))
          microbiologyReportObjDto.organismUnitC = this.organismUnitConvertToHtmlForPower(microbiologyReportObjDto.organismUnitC);
        patientTestReportDto.setMicrobiologyResult(microbiologyReportObjDto);
        params.put("microbiologyResult", microbiologyReportObjDto);
      }
      patientTestReportDto = getPatientTestReportDto(patientTestReportDto, patientTestDetailDto);
      /*if (pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.HEMATOLOGY)) {
        patientTestReportDto.setTestItemName(!CollectionUtils.isEmpty(patientTestResultProjectionTwos) ? patientTestResultProjectionTwos.get(0).getTestItemName() : "");
      }*/
      patientTestReportDto.setDepartmentName(patientTestResultProjectionTwos.get(0).getDepartmentName());
      patientTestReportDto.setReferredByDoctorName(patientTestResultProjectionTwos.get(0).getDoctorName());
      patientTestReportDto.setSampleName(patientTestResultProjectionTwos.get(0).getTestSampleName());

    } else {
      params.put("reportTitle", pathologyReportRequestDto.getReportTemplateEnum().getValue().toUpperCase());
    }
    if (Objects.nonNull(finalizedByEmployeeDto)) {
      patientTestReportDto.setFinalizedByName(finalizedByEmployeeDto.getFullName());
      patientTestReportDto.setSignatory(finalizedByEmployeeDto.getSignatory());
    }

    if (Objects.nonNull(verifiedByEmployeeDto)) {
      patientTestReportDto.setVerifiedByName(verifiedByEmployeeDto.getFullName());
      patientTestReportDto.setVerifiedBySignatory(verifiedByEmployeeDto.getSignatory());
    }
    patientTestReportDto.setDuplicate(isDuplicate);
    if (null != patientTestDto.getInvoiceDate())
      patientTestReportDto.setInvoiceDateStr(DateUtility.getStringFromDateTime(patientTestDto.getInvoiceDate(), "dd/MM/yy hh:mm a"));

    patientTestReportDto.setAnalyzerInformation("(Estimated Results are Carried Out by Thermo Indiko Plus Analyzer)");

    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params,
        new JRBeanCollectionDataSource(Collections.singleton(patientTestReportDto)));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public Date dateTimeConverter(LocalDateTime localDateTime) {
    return Objects.nonNull(localDateTime) ? Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant()) : null;
  }

  private PatientTestReportDto getPatientTestReportDto(PatientTestReportDto patientTestReportDto, PatientTestDetailDto patientTestDetailDto) {
    return patientTestReportDto.setCollectedAt(dateTimeConverter(patientTestDetailDto.getCollectedAt()))
        .setReceivedAt(dateTimeConverter(patientTestDetailDto.getReceivedAt()))
        .setFinalizedAt(dateTimeConverter(patientTestDetailDto.getFinalizedAt()))
        .setComments(patientTestDetailDto.getComment())
        .setInterpretation(patientTestDetailDto.getInterpretation())
        .setTestMethod(patientTestDetailDto.getTestMethod())
        .setCollectedAtStr(DateUtility.getStringFromDateTime(patientTestDetailDto.getCollectedAt(), "dd/MM/yy hh:mm a"))
        .setReceivedAtStr(DateUtility.getStringFromDateTime(patientTestDetailDto.getReceivedAt(), "dd/MM/yy hh:mm a"))
        .setFinalizedAtStr(DateUtility.getStringFromDateTime(patientTestDetailDto.getFinalizedAt(), "dd/MM/yy hh:mm a"))
        .setReportNcId(patientTestDetailDto.getReportNcId());
  }

  public InputStream getReportFile(PathologyReportRequestDto pathologyReportRequestDto) {
    InputStream reportFile = null;
    if (pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.HEMATOLOGY)) {
      if (pathologyReportRequestDto.getReportGroup().equals(Constants.True)) {
        reportFile = pathologyReportRequestDto.isIslogo()
            ? this.getClass().getResourceAsStream("/reports/jrxml/haematology_report_one_logo.jrxml")
            : this.getClass().getResourceAsStream("/reports/jrxml/haematology_report_one.jrxml");
      } else {
        reportFile = pathologyReportRequestDto.isIslogo()
            ? this.getClass().getResourceAsStream("/reports/jrxml/haematology_report_zero_logo.jrxml")
            : this.getClass().getResourceAsStream("/reports/jrxml/haematology_report_zero.jrxml");
      }
    } else if (pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.BIOCHEMISTRY)
        || pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.SEROLOGY)) {

      reportFile = pathologyReportRequestDto.isIslogo()
          ? this.getClass().getResourceAsStream("/reports/jrxml/biochemistry_report_with_logo.jrxml")
          : this.getClass().getResourceAsStream("/reports/jrxml/biochemistry_report.jrxml");

    } else if (pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.MICROBIOLOGY)) {
      reportFile = pathologyReportRequestDto.isIslogo()
          ? this.getClass().getResourceAsStream("/reports/jrxml/microbiology_report_logo.jrxml")
          : this.getClass().getResourceAsStream("/reports/jrxml/microbiology_report.jrxml");
    } else if (pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.BLOOD_BANK)) {
      reportFile = pathologyReportRequestDto.isIslogo()
          ? this.getClass().getResourceAsStream("/reports/jrxml/transfusion_medicine_report_logo.jrxml")
          : this.getClass().getResourceAsStream("/reports/jrxml/transfusion_medicine_report.jrxml");
    } else if (pathologyReportRequestDto.getReportTemplateEnum().equals(ReportTemplateEnum.PBF)) {
      reportFile = pathologyReportRequestDto.isIslogo()
          ? this.getClass().getResourceAsStream("/reports/jrxml/pbf_report_with_logo.jrxml")
          : this.getClass().getResourceAsStream("/reports/jrxml/pbf_report.jrxml");
    }
    return reportFile;
  }

  public PatientTestResultPreviewReportDto generateLaboratoryHematologyPreviewReport(
      PathologyReportRequestDto pathologyReportRequestDto) {
    TestTemplateDto testTemplateDto = testTemplateSetupService.getTestTemplateSetup(
        pathologyReportRequestDto.getTestTemplateId());
    List<PatientTestResultProjectionTwo> patientTestResultProjectionTwos = getSingleAttributeItemEmpty(
        patientTestService.getPatientTestForTestResult(pathologyReportRequestDto));
    PatientTestDto patientTestDto = patientTestService.getById(pathologyReportRequestDto.getPatientTestId());
    PatientTestDetailDto patientTestDetailDto;
    PatientTestReportDto patientTestReportDto = new PatientTestReportDto();
    BeanUtils.copyProperties(patientTestDto, patientTestReportDto);
    patientTestReportDto.setAge(Utils.getAge(patientTestReportDto.getDob()));
    if (patientTestResultProjectionTwos.size() > 0) {
      patientTestReportDto.setDepartmentName(patientTestResultProjectionTwos.get(0).getDepartmentName());
      patientTestReportDto.setSampleName(patientTestResultProjectionTwos.get(0).getTestSampleName());
      patientTestDetailDto = patientTestDetailService.getByTestItemIdAndPatientTestId(
          patientTestResultProjectionTwos.get(0).getTestItemId(), pathologyReportRequestDto.getPatientTestId());
      patientTestReportDto.setCollectedAt(dateTimeConverter(patientTestDetailDto.getCollectedAt()));
      patientTestReportDto.setReceivedAt(dateTimeConverter(patientTestDetailDto.getReceivedAt()));
    }
    return PatientTestResultPreviewReportDto.builder().patientTestDto(patientTestDto).testTemplateDto(testTemplateDto)
        .patientTestResultProjectionTwos(patientTestResultProjectionTwos).build();
  }

  @Transactional
  public Boolean resultEntryAddendum(PatientTestResultEntrySaveDto patientTestResultEntrySaveDto) {
    if (this.savePatientTestEntry(patientTestResultEntrySaveDto)) {
      Optional<PatientTestDetail> patientTestDetail = patientTestDetailRepository.findById(
          patientTestResultEntrySaveDto.getPatientTestDetailId());
      if (patientTestDetail.isPresent()) {
        patientTestDetail.get().setAddendumStatus(true);
        patientTestDetail.get().setStatus(PathologyStatusEnum.REPORT_FINALIZED);
        patientTestDetailRepository.save(patientTestDetail.get());
      }
      return true;
    } else {
      return false;
    }
  }

  @Transactional
  public Boolean savePatientTestEntry(PatientTestResultEntrySaveDto patientTestResultEntrySaveDto) {
    PatientTestDetail patientTestDetailFromDB = new PatientTestDetail();
    TestItem testItem = null;
    if (null != patientTestResultEntrySaveDto.getPatientTestResultEntryItemDtoList() && patientTestResultEntrySaveDto.getPatientTestResultEntryItemDtoList().size() == 0 && !Constants.MICROBIOLOGY.equals(patientTestResultEntrySaveDto.getDepartment())) {
      throw new UserInformException("PatientTestResultEntryItemDtoList cannot be empty!");
    } else {
      for (PatientTestResultEntryItemDto patientTestResultEntryItemDto
          : patientTestResultEntrySaveDto.getPatientTestResultEntryItemDtoList()) {
        if (null != patientTestResultEntrySaveDto.getPatientTestResultEntryItemDtoList().get(0).getPatientTestDetailId())
          patientTestDetailFromDB = patientTestDetailRepository.findById(patientTestResultEntryItemDto.getPatientTestDetailId())
              .orElseThrow(() -> new NotFoundException("Patient Test Detail ", "",
                  patientTestResultEntrySaveDto.getPatientTestResultEntryItemDtoList().get(0).getPatientTestDetailId()));

        if (patientTestResultEntrySaveDto.getPatientTestResultEntryItemDtoList().size() > 0
            && null != patientTestResultEntrySaveDto.getPatientTestResultEntryItemDtoList().get(0).getItemId()) {
          testItem = testItemRepository.findById(patientTestResultEntryItemDto.getItemId()).orElse(null);
        }
        PatientTestResult patientTestResult = StringUtils.isNotBlank(patientTestResultEntryItemDto.getId())
            ? patientTestResultRepository.findById(patientTestResultEntryItemDto.getId())
            .orElseThrow(() -> new NotFoundException("Patient Test Result", "", patientTestResultEntryItemDto.getId())) : new PatientTestResult();
        if (null != patientTestResultEntryItemDto.getItemId()) {
          patientTestResult.setTestItem(testItem);
        }
        patientTestResult.setResult(patientTestResultEntryItemDto.getResult());
        patientTestResult.setResult1(patientTestResultEntryItemDto.getResult1());
        patientTestResult.setResult2(patientTestResultEntryItemDto.getResult2());
        patientTestResult.setResult3(patientTestResultEntryItemDto.getResult3());
        patientTestResult.setUnit(patientTestResultEntryItemDto.getUnit());
        patientTestResult.setAttributeName(patientTestResultEntryItemDto.getAttributeName());
        patientTestResult.setAttributeSerialNo(patientTestResultEntryItemDto.getAttributeSerialNo());
        patientTestResult.setNormalRange(patientTestResultEntryItemDto.getNormalRange());
        patientTestResult.setShowInd(patientTestResultEntryItemDto.getShowInd());
        patientTestResult.setPatientTestDetail(patientTestDetailFromDB);
        patientTestResult.setTestMethod(patientTestResultEntrySaveDto.getTestMethod());
        if (StringUtils.isBlank(patientTestResult.getTestItemAttributeGroupId()) && StringUtils.isNotBlank(patientTestResultEntryItemDto.getAttributeGroupId()))
          patientTestResult.setTestItemAttributeGroup(testItemAttributeGroupRepository.findById(patientTestResultEntryItemDto.getAttributeGroupId()).orElse(null));

        if (null == patientTestResultEntryItemDto.getId() && null != patientTestResultEntryItemDto.getPatientTestDetailId()) {
          patientTestResult.setPatientTestDetail(patientTestDetailFromDB);
        }
        patientTestResultRepository.save(patientTestResult);
      }
    }
    PatientTestDetail patientTestDetail = new PatientTestDetail();
    if (null != patientTestResultEntrySaveDto.getPatientTestDetailId()) {
      patientTestDetail = patientTestDetailRepository.findById(patientTestResultEntrySaveDto.getPatientTestDetailId())
          .orElseThrow(() -> new NotFoundException("Patient Test Detail ", "",
              patientTestResultEntrySaveDto.getPatientTestDetailId()));
    } else {
      patientTestDetail =
          patientTestResultRepository.findById(patientTestResultEntrySaveDto.getPatientTestResultEntryItemDtoList().get(0).getId())
              .orElseThrow(() -> new NotFoundException("Patient Test Result", "",
                  patientTestResultEntrySaveDto.getPatientTestResultEntryItemDtoList().get(0))).getPatientTestDetail();
    }

    patientTestDetailRepository.findByReportNcId(patientTestResultEntrySaveDto.getReportNcId()).forEach(patientTestDetail1 -> {

      if (!StringUtils.isEmpty(patientTestResultEntrySaveDto.getPreparedBy())) {
        patientTestDetail1.setPreparedBy(patientTestResultEntrySaveDto.getPreparedBy());
        patientTestDetail1.setPreparedByName(patientTestResultEntrySaveDto.getPreparedByName());
        patientTestDetail1.setPreparedAt(LocalDateTime.now());
        patientTestDetail1.setStatus(PathologyStatusEnum.RESULT_ENTRY);
      }
      if (!StringUtils.isEmpty(patientTestResultEntrySaveDto.getVerifiedBy())) {
        patientTestDetail1.setVerifiedBy(patientTestResultEntrySaveDto.getVerifiedBy());
        patientTestDetail1.setVerifiedByName(patientTestResultEntrySaveDto.getVerifiedByName());
        patientTestDetail1.setVerifiedAt(LocalDateTime.now());
        patientTestDetail1.setStatus(PathologyStatusEnum.REPORT_VERIFIED);
      }
      if (!StringUtils.isEmpty(patientTestResultEntrySaveDto.getFinalizedBy())) {
        patientTestDetail1.setFinalizedBy(patientTestResultEntrySaveDto.getFinalizedBy());
        patientTestDetail1.setFinalizedByName(patientTestResultEntrySaveDto.getFinalizedByName());
        patientTestDetail1.setFinalizedAt(LocalDateTime.now());
        patientTestDetail1.setStatus(PathologyStatusEnum.REPORT_FINALIZED);
      }
      patientTestDetail1.setComment(patientTestResultEntrySaveDto.getComments());
      patientTestDetail1.setInterpretation(patientTestResultEntrySaveDto.getInterpretation());
      patientTestDetail1.setTestMethod(patientTestResultEntrySaveDto.getTestMethod());


      patientTestDetail1.setPrintedBy(currentEmployeeProvider.getCurrentEmployee().getId());
      patientTestDetail1.setPrintedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
      patientTestDetail1.setPrintedAt(LocalDateTime.now());
      if (patientTestDetail1.getPrintedCount() == null) {
        patientTestDetail1.setPrintedCount(1);
      } else {
        patientTestDetail1.setPrintedCount(patientTestDetail1.getPrintedCount() + 1);
      }
    });

    if (Objects.isNull(testItem)) {
      testItem = testItemRepository.findById(patientTestDetail.getTestItemId()).orElseThrow(() -> new UserInformException("Test item is not found!"));
    }
    this.patientTestDetailStatusUpdate(PatientTestResultUpdateStatusDto
        .builder()
        .departmentId(patientTestDetail.getDepartmentId())
        .finalizeByEmployeeId(patientTestDetail.getFinalizedBy())
        .preparedByEmployeeId(patientTestDetail.getPreparedBy())
        .verifiedByEmployeeId(patientTestDetail.getVerifiedBy())
        .patientTestDetailId(patientTestDetail.getId())
        .reportNcId(patientTestDetail.getReportNcId())
        .reportGroup(testItem.getReportGroup())
        .sampleCollectionStatus(patientTestDetail.getStatus())
        .build());
    return true;
  }

  List<PatientTestResultProjectionTwo> getSingleAttributeItemEmpty(List<PatientTestResultProjectionTwo> patientTestResultProjectionTwos) {
    String matchValue = StringUtils.EMPTY;
    for (int i = 0; i < patientTestResultProjectionTwos.size(); i++) {
      String testItemName = patientTestResultProjectionTwos.get(i).getTestItemName();

      if (patientTestResultProjectionTwos.size() == 1) {
        patientTestResultProjectionTwos.get(i).setTestItemName("");
      } else if (i + 1 == patientTestResultProjectionTwos.size() && !matchValue.equals(testItemName)) {
        patientTestResultProjectionTwos.get(i).setTestItemName("");
      } else if (i + 1 < patientTestResultProjectionTwos.size()) {
        if (!patientTestResultProjectionTwos.get(i + 1).getTestItemName().equalsIgnoreCase(testItemName) && !testItemName.equalsIgnoreCase(matchValue)) {
          patientTestResultProjectionTwos.get(i).setTestItemName("");
        } else {
          matchValue = patientTestResultProjectionTwos.get(i).getTestItemName();
        }
      }
    }
    return patientTestResultProjectionTwos;
  }

  public boolean isReportNcIdExist(String reportNcId) {

    final QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    final JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);
    List<PatientTestDetail> patientTestDetailList = new ArrayList<>();
    patientTestDetailList = query
        .from(qPatientTestDetail)
        .where(qPatientTestDetail.reportNcId.eq(reportNcId))
        .fetch();

    if (!CollectionUtils.isEmpty(patientTestDetailList) && patientTestDetailList.size() > 0) {
      return true;
    } else return false;

  }

  public AnalyzerTestResultEntryProjection saveAnalyzerTestResult(AnalyzerTestResultDto analyzerTestResultDto) {

    QPatientTestDetail qPatientTestDetail = QPatientTestDetail.patientTestDetail;
    QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
    QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
    QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;

    JPAQuery<PatientTestDetail> query = new JPAQuery<>(entityManager);

    var patientTestResultEntry = query
        .select(new QAnalyzerTestResultEntryProjection(qPatientTestDetail.id,qAnalyzerAttributeAligning.analyzerId,
            qTestItemAttribute.testItemId, qTestItemAttribute.id,qTestItemAttribute.attributeSerialNo,
            qTestItemAttribute.attributeName, qTestItemAttribute.testItemAttributeGroupId,
            qTestItemAttribute.attributeGroupSerialNo,qTestItemAttribute.testItemAttributeGroup.attributeGroupName,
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
            .and(qAnalyzerAttributeAligning.analyzerAttributeUid.equalsIgnoreCase(analyzerTestResultDto.getAnalyzerAttributeUid()))
            .and(qAnalyzerAttributeAligning.analyzerUid.equalsIgnoreCase(analyzerTestResultDto.getAnalyzerUid()))
        )
        .fetchFirst();

    if(ObjectUtils.isNotEmpty(patientTestResultEntry)){
      PatientTestResult patientTestResult=new PatientTestResult();
      patientTestResult.setPatientTestDetail(new PatientTestDetail().setPatientTestId(patientTestResultEntry.getPatientTestDetailId()));
      patientTestResult.setAnalyzerId(patientTestResultEntry.getAnalyzerId());
      patientTestResult.setTestItem(new TestItem().setId(patientTestResultEntry.getItemId()));
      patientTestResult.setTestItemAttributeId(patientTestResultEntry.getTestItemAttributeId());
      patientTestResult.setAttributeSerialNo(patientTestResultEntry.getAttributeSerialNo());
      patientTestResult.setAttributeName(patientTestResultEntry.getAttributeName());
      patientTestResult.setTestItemAttributeGroup(new TestItemAttributeGroup().setId(patientTestResultEntry.getAttributeGroupId()));
      patientTestResult.setAttributeGroupSerialNo(patientTestResultEntry.getAttributeGroupSerialNo());
      patientTestResult.setOriginalResult(patientTestResultEntry.getOriginalResult());
      patientTestResult.setResult(patientTestResultEntry.getResult());
      patientTestResult.setUnit(patientTestResultEntry.getUnit());
      patientTestResult.setNormalRange(patientTestResultEntry.getNormalRange());
      patientTestResult.setShowInd(patientTestResultEntry.getShowInd());
      patientTestResultRepository.save(patientTestResult);
    }

    return patientTestResultEntry;

  }

  private String organismUnitConvertToHtmlForPower(String unit) {
    String[] arr1 = unit.split("\\˄");
    return arr1[0] + "<sup>" + arr1[1] + "</sup>";
  }
}
