package co.egen.somch.lis.service.transform;

import co.egen.somch.common.utill.AgeUtil;
import co.egen.somch.lis.dto.*;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.PatientTestResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PatientTestDetailTransformService {

  public static PatientTestDetailDto toPatientTestDetailDto(PatientTestDetail patientTestDetail, PatientTestDetailDto patientTestDetailDto) {
    return patientTestDetailDto.setId(patientTestDetail.getId())
            .setPatientTestId(patientTestDetail.getPatientTestId())
            .setInvoiceDetailId(patientTestDetail.getInvoiceDetailId())
            .setTestItemId(patientTestDetail.getTestItemId())
            .setTestItemName(patientTestDetail.getTestItemName())
            .setTestItemCode(patientTestDetail.getTestItemCode())
            .setTestSampleId(patientTestDetail.getTestSampleId())
            .setTestSampleName(patientTestDetail.getTestSampleName())
            .setTestSampleContainerId(patientTestDetail.getTestSampleContainerId())
            .setAutoApproved(patientTestDetail.getAutoApproved())
            .setStatus(patientTestDetail.getStatus())
            .setDepartmentId(patientTestDetail.getDepartmentId())
            .setDepartmentName(patientTestDetail.getDepartmentName())
            .setCanceled(patientTestDetail.getCanceled())
            .setCanceledBy(patientTestDetail.getCanceledBy())
            .setCanceledByName(patientTestDetail.getCanceledByName())
            .setCollectedAt(patientTestDetail.getCollectedAt())
            .setReceivedBy(patientTestDetail.getReceivedBy())
            .setReceivedByName(patientTestDetail.getReceivedByName())
            .setReceivedAt(patientTestDetail.getReceivedAt())
            .setPreparedBy(patientTestDetail.getPreparedBy())
            .setPreparedByName(patientTestDetail.getPreparedByName())
            .setPreparedAt(patientTestDetail.getPreparedAt())
            .setVerifiedBy(patientTestDetail.getVerifiedBy())
            .setVerifiedByName(patientTestDetail.getVerifiedByName())
            .setVerifiedAt(patientTestDetail.getVerifiedAt())
            .setFinalizedBy(patientTestDetail.getFinalizedBy())
            .setFinalizedByName(patientTestDetail.getFinalizedByName())
            .setFinalizedAt(patientTestDetail.getFinalizedAt())
            .setPrintedCount(patientTestDetail.getPrintedCount())
            .setPrintedBy(patientTestDetail.getPrintedBy())
            .setPrintedByName(patientTestDetail.getPrintedByName())
            .setPrintedAt(patientTestDetail.getPrintedAt())
            .setReportReceivedBy(patientTestDetail.getReportReceivedBy())
            .setReportReceivedByName(patientTestDetail.getReportReceivedByName())
            .setReportReceivedAt(patientTestDetail.getReportReceivedAt())
            .setReportDeliveredBy(patientTestDetail.getReportDeliveredBy())
            .setReportDeliveredByName(patientTestDetail.getReportDeliveredByName())
            .setReportNcId(patientTestDetail.getReportNcId())
            .setComment(patientTestDetail.getComment())
            .setInterpretation(patientTestDetail.getInterpretation())
            .setTestMethod(patientTestDetail.getTestMethod())
            .setDonorRegistrationId(patientTestDetail.getDonorRegistrationId())
            .setDonorRegistrationName(patientTestDetail.getDonorRegistrationName())
            .setReportDeliveredAt(patientTestDetail.getReportDeliveredAt());
  }

  public static PatientTestDetail toPatientTestDetail(PatientTestDetailDto patientTestDetailDto, PatientTestDetail patientTestDetail) {
    return patientTestDetail.setId(patientTestDetailDto.getId())
            .setPatientTestId(patientTestDetailDto.getPatientTestId())
            .setInvoiceDetailId(patientTestDetailDto.getInvoiceDetailId())
            .setTestItemId(patientTestDetailDto.getTestItemId())
            .setTestItemName(patientTestDetailDto.getTestItemName())
            .setTestItemCode(patientTestDetailDto.getTestItemCode())
            .setTestSampleId(patientTestDetailDto.getTestSampleId())
            .setTestSampleName(patientTestDetailDto.getTestSampleName())
            .setTestSampleContainerId(patientTestDetailDto.getTestSampleContainerId())
            .setAutoApproved(patientTestDetailDto.getAutoApproved())
            .setStatus(patientTestDetailDto.getStatus())
            .setDepartmentId(patientTestDetailDto.getDepartmentId())
            .setDepartmentName(patientTestDetailDto.getDepartmentName())
            .setCanceled(patientTestDetailDto.getCanceled())
            .setCanceledBy(patientTestDetailDto.getCanceledBy())
            .setCanceledByName(patientTestDetailDto.getCanceledByName())
            .setCollectedAt(patientTestDetailDto.getCollectedAt())
            .setReceivedBy(patientTestDetailDto.getReceivedBy())
            .setReceivedByName(patientTestDetailDto.getReceivedByName())
            .setReceivedAt(patientTestDetailDto.getReceivedAt())
            .setPreparedBy(patientTestDetailDto.getPreparedBy())
            .setPreparedByName(patientTestDetailDto.getPreparedByName())
            .setPreparedAt(patientTestDetailDto.getPreparedAt())
            .setVerifiedBy(patientTestDetailDto.getVerifiedBy())
            .setVerifiedByName(patientTestDetailDto.getVerifiedByName())
            .setVerifiedAt(patientTestDetailDto.getVerifiedAt())
            .setFinalizedBy(patientTestDetailDto.getFinalizedBy())
            .setFinalizedByName(patientTestDetailDto.getFinalizedByName())
            .setFinalizedAt(patientTestDetailDto.getFinalizedAt())
            .setPrintedCount(patientTestDetailDto.getPrintedCount())
            .setPrintedBy(patientTestDetailDto.getPrintedBy())
            .setPrintedByName(patientTestDetailDto.getPrintedByName())
            .setPrintedAt(patientTestDetailDto.getPrintedAt())
            .setReportNcId(patientTestDetailDto.getReportNcId())
            .setComment(patientTestDetailDto.getComment())
            .setTestMethod(patientTestDetailDto.getTestMethod())
            .setReportReceivedBy(patientTestDetailDto.getReportReceivedBy())
            .setReportReceivedByName(patientTestDetailDto.getReportReceivedByName())
            .setReportReceivedAt(patientTestDetailDto.getReportReceivedAt())
            .setReportDeliveredBy(patientTestDetailDto.getReportDeliveredBy())
            .setReportDeliveredByName(patientTestDetailDto.getReportDeliveredByName())
            .setReportDeliveredAt(patientTestDetailDto.getReportDeliveredAt());
  }

  public static ReportEntryDetailDto toReportEntryDetailDto(PatientTestDetail entity, ReportEntryDetailDto dto) {
    return dto.setId(entity.getId())
      .setDepartmentName(entity.getTestItem().getDepartmentName())
      .setTestItemId(entity.getTestItemId())
      .setItemName(entity.getTestItem().getName())
      .setPatientNcId(entity.getPatientTest().getPatientNcId())
      .setPatientName(entity.getPatientTest().getPatientName())
      .setGenderName(entity.getPatientTest().getGenderName())
      .setPatientAge(null != entity.getPatientTest().getDob() ? AgeUtil.getAge(entity.getPatientTest().getDob(), LocalDate.now(), AgeUtil.AGE_SHORT_FORMATTER) : "")
      .setPrescriptionNcId(entity.getPatientTest().getPrescriptionNcId())
      .setAdmissionNcId(entity.getPatientTest().getAdmissionNcId())
      .setBarcodeNcId(entity.getSampleCollection().getBarcodeUid())
      .setReportText(entity.getReportText())
      .setStatus(entity.getStatus())
      .setPreparedBy(entity.getPreparedBy())
      .setPreparedByName(entity.getPreparedByName())
      .setVerifiedBy(entity.getVerifiedBy())
      .setVerifiedByName(entity.getVerifiedByName())
      .setFinalizedBy(entity.getFinalizedBy())
      .setFinalizedByName(entity.getFinalizedByName());
  }


  public static List<PatientTestDetailDto> toPatientTestDetailDtoList(List<PatientTestDetail> patientTestDetails, List<PatientTestDetailDto> patientTestDetailDtoList) {
    patientTestDetails.forEach(patientTestDetail -> patientTestDetailDtoList.add(toPatientTestDetailDto(patientTestDetail, new PatientTestDetailDto())));
    return patientTestDetailDtoList;
  }

  public static Page<PatientTestDetailDto> toPatientTestDetailDtoPage(Page<PatientTestDetail> patientTestDetailPage, Pageable pageable) {
    List<PatientTestDetailDto> patientTestDetailDtoList = new ArrayList<>();
    return new PageImpl<>(toPatientTestDetailDtoList(patientTestDetailPage.getContent(), patientTestDetailDtoList), pageable, patientTestDetailPage.getTotalElements());
  }


  public static PatientTestDetailDto patientTestDetailDto(PatientTestDetail patientTestDetail) {
    return new PatientTestDetailDto()
      .setPatientTestDto(
        Objects.nonNull(patientTestDetail.getPatientTest()) ?
          new PatientTestDto()
            .setId(patientTestDetail.getPatientTest().getId())
            .setPatientName(patientTestDetail.getPatientTest().getPatientName())
            .setPatientNcId(patientTestDetail.getPatientTest().getPatientNcId())
            .setPrescriptionNcId(patientTestDetail.getPrescriptionNcId())
            .setInvoiceNcId(patientTestDetail.getPatientTest().getInvoiceNcId())
            .setPrescriptionNcId(patientTestDetail.getPatientTest().getPrescriptionNcId())
                  .setAdmissionNcId(patientTestDetail.getPatientTest().getAdmissionNcId())
                  .setBedName(patientTestDetail.getPatientTest().getBedName())
                  .setBedId(patientTestDetail.getPatientTest().getBedId())
                  .setWardId(patientTestDetail.getPatientTest().getWardId())
                  .setWardName(patientTestDetail.getPatientTest().getWardName())
          : null)
      .setTestItemDto(Objects.nonNull(patientTestDetail.getTestItem()) ?
        new TestItemDto()
          .setId(patientTestDetail.getTestItem().getId())
          .setName(patientTestDetail.getTestItem().getName())
          .setCode(patientTestDetail.getTestItem().getCode())
          .setRate(patientTestDetail.getTestItem().getRate())
          .setDepartmentId(patientTestDetail.getTestItem().getDepartmentId())
          .setDepartmentName(patientTestDetail.getTestItem().getDepartmentName())
          .setTestSampleId(patientTestDetail.getTestItem().getTestSampleId())
          .setTestSampleName(patientTestDetail.getTestItem().getTestSampleName())
          .setSampleContainerId(patientTestDetail.getTestItem().getSampleContainerId())
          .setSampleContainerName(patientTestDetail.getTestItem().getSampleContainerName())
          .setTestTemplateId(patientTestDetail.getTestItem().getTestTemplateId())
          .setTestTemplateName(patientTestDetail.getTestItem().getTestTemplateName())
          .setReportTemplateEnumKey(patientTestDetail.getTestItem().getReportTemplateEnumKey())
          .setNormalReportTime(patientTestDetail.getTestItem().getNormalReportTime())
          .setUrgentReportTime(patientTestDetail.getTestItem().getUrgentReportTime())
          .setReportGroup(patientTestDetail.getTestItem().getReportGroup())
          .setLaboratoryInd(patientTestDetail.getTestItem().getLaboratoryInd())
          .setPathologyInd(patientTestDetail.getTestItem().getPathologyInd())
          .setBloodBankInd(patientTestDetail.getTestItem().getBloodBankInd())
        : null
      )
      .setTestItemName(patientTestDetail.getTestItemName())
      .setId(patientTestDetail.getId())
      .setStatus(patientTestDetail.getStatus())
      .setReportDeliveredAt(patientTestDetail.getReportDeliveredAt())
      .setFinalizedAt(patientTestDetail.getFinalizedAt())
      .setCollectedByName(patientTestDetail.getCollectedByName())
      .setCollectedAt(patientTestDetail.getCollectedAt())
      .setVerifiedByName(patientTestDetail.getVerifiedByName())
      .setVerifiedAt(patientTestDetail.getVerifiedAt())
      .setFinalizedBy(patientTestDetail.getFinalizedBy())
      .setFinalizedByName(patientTestDetail.getFinalizedByName())
      .setDepartmentId(patientTestDetail.getDepartmentId())
      .setDepartmentName(patientTestDetail.getDepartmentName())
      .setUrgentFlag(patientTestDetail.getUrgentFlag())
      .setInterpretation(patientTestDetail.getInterpretation())
      .setComment(patientTestDetail.getComment())
      .setUrgentFlag(patientTestDetail.getUrgentFlag())
      .setInterpretation(patientTestDetail.getInterpretation())
      .setComment(patientTestDetail.getComment())
      .setCanceled(patientTestDetail.getCanceled())
      .setPrintedAt(patientTestDetail.getPrintedAt())
      .setPrescriptionInvestigationId(patientTestDetail.getPrescriptionInvestigationId())
      .setCreatedDate(patientTestDetail.getCreatedDate())
      .setReportNcId(patientTestDetail.getReportNcId());
  }


  public static PatientTestDetailDto patientTestDetailDtoWithPatientTestResultDtoList(PatientTestDetail patientTestDetail) {
    return new PatientTestDetailDto()
      .setPatientTestDto(
        Objects.nonNull(patientTestDetail.getPatientTest()) ?
          new PatientTestDto()
            .setId(patientTestDetail.getPatientTest().getId())
            .setPatientName(patientTestDetail.getPatientTest().getPatientName())
            .setPatientNcId(patientTestDetail.getPatientTest().getPatientNcId())
            .setPrescriptionNcId(patientTestDetail.getPrescriptionNcId())
            .setInvoiceNcId(patientTestDetail.getPatientTest().getInvoiceNcId())
            .setPrescriptionNcId(patientTestDetail.getPatientTest().getPrescriptionNcId())
          : null)
      .setTestItemDto(Objects.nonNull(patientTestDetail.getTestItem()) ?
        new TestItemDto()
          .setId(patientTestDetail.getTestItem().getId())
          .setName(patientTestDetail.getTestItem().getName())
          .setCode(patientTestDetail.getTestItem().getCode())
          .setRate(patientTestDetail.getTestItem().getRate())
          .setDepartmentId(patientTestDetail.getTestItem().getDepartmentId())
          .setDepartmentName(patientTestDetail.getTestItem().getDepartmentName())
          .setTestSampleId(patientTestDetail.getTestItem().getTestSampleId())
          .setTestSampleName(patientTestDetail.getTestItem().getTestSampleName())
          .setSampleContainerId(patientTestDetail.getTestItem().getSampleContainerId())
          .setSampleContainerName(patientTestDetail.getTestItem().getSampleContainerName())
          .setTestTemplateId(patientTestDetail.getTestItem().getTestTemplateId())
          .setTestTemplateName(patientTestDetail.getTestItem().getTestTemplateName())
          .setReportTemplateEnumKey(patientTestDetail.getTestItem().getReportTemplateEnumKey())
          .setNormalReportTime(patientTestDetail.getTestItem().getNormalReportTime())
          .setUrgentReportTime(patientTestDetail.getTestItem().getUrgentReportTime())
          .setReportGroup(patientTestDetail.getTestItem().getReportGroup())
          .setLaboratoryInd(patientTestDetail.getTestItem().getLaboratoryInd())
          .setPathologyInd(patientTestDetail.getTestItem().getPathologyInd())
          .setBloodBankInd(patientTestDetail.getTestItem().getBloodBankInd())
        : null
      )
      .setPatientTestResultDtoList(CollectionUtils.isEmpty(patientTestDetail.getPatientTestResultList()) ?
        List.of() :
        patientTestDetail.getPatientTestResultList().parallelStream()
          .map(PatientTestResultTransformService::toPatientTestResultDto).collect(Collectors.toList())
      )
      .setTestItemName(patientTestDetail.getTestItemName())
      .setId(patientTestDetail.getId())
      .setStatus(patientTestDetail.getStatus())
      .setReportDeliveredAt(patientTestDetail.getReportDeliveredAt())
      .setFinalizedAt(patientTestDetail.getFinalizedAt())
      .setCollectedByName(patientTestDetail.getCollectedByName())
      .setCollectedAt(patientTestDetail.getCollectedAt())
      .setVerifiedByName(patientTestDetail.getVerifiedByName())
      .setVerifiedAt(patientTestDetail.getVerifiedAt())
      .setFinalizedBy(patientTestDetail.getFinalizedBy())
      .setFinalizedByName(patientTestDetail.getFinalizedByName())
      .setDepartmentId(patientTestDetail.getDepartmentId())
      .setDepartmentName(patientTestDetail.getDepartmentName())
      .setUrgentFlag(patientTestDetail.getUrgentFlag())
      .setInterpretation(patientTestDetail.getInterpretation())
      .setComment(patientTestDetail.getComment())
      .setUrgentFlag(patientTestDetail.getUrgentFlag())
      .setInterpretation(patientTestDetail.getInterpretation())
      .setComment(patientTestDetail.getComment())
      .setCanceled(patientTestDetail.getCanceled())
      .setPrintedAt(patientTestDetail.getPrintedAt())
      .setReportNcId(patientTestDetail.getReportNcId())
      .setCreatedDate(patientTestDetail.getCreatedDate());

  }

  private static Object toPatientTestResultDto(PatientTestResult e) {
    return null;
  }


  public static PatientTestDetail toPatientTestDetail(PatientTestDetailDto patientTestDetailDto) {
    return new PatientTestDetail().setId(patientTestDetailDto.getId())
      .setPatientTestId(patientTestDetailDto.getPatientTestId())
      .setInvoiceDetailId(patientTestDetailDto.getInvoiceDetailId())
      .setTestItemId(patientTestDetailDto.getTestItemId())
      .setTestItemName(patientTestDetailDto.getTestItemName())
      .setTestItemCode(patientTestDetailDto.getTestItemCode())
      .setTestSampleId(patientTestDetailDto.getTestSampleId())
      .setTestSampleName(patientTestDetailDto.getTestSampleName())
      .setTestSampleContainerId(patientTestDetailDto.getTestSampleContainerId())
      .setAutoApproved(patientTestDetailDto.getAutoApproved())
      .setStatus(patientTestDetailDto.getStatus())
      .setDepartmentId(patientTestDetailDto.getDepartmentId())
      .setDepartmentName(patientTestDetailDto.getDepartmentName())
      .setCanceled(patientTestDetailDto.getCanceled())
      .setCanceledBy(patientTestDetailDto.getCanceledBy())
      .setCanceledByName(patientTestDetailDto.getCanceledByName())
      .setCollectedAt(patientTestDetailDto.getCollectedAt())
      .setReceivedBy(patientTestDetailDto.getReceivedBy())
      .setReceivedByName(patientTestDetailDto.getReceivedByName())
      .setReceivedAt(patientTestDetailDto.getReceivedAt())
      .setPreparedBy(patientTestDetailDto.getPreparedBy())
      .setPreparedByName(patientTestDetailDto.getPreparedByName())
      .setPreparedAt(patientTestDetailDto.getPreparedAt())
      .setVerifiedBy(patientTestDetailDto.getVerifiedBy())
      .setVerifiedByName(patientTestDetailDto.getVerifiedByName())
      .setVerifiedAt(patientTestDetailDto.getVerifiedAt())
      .setFinalizedBy(patientTestDetailDto.getFinalizedBy())
      .setFinalizedByName(patientTestDetailDto.getFinalizedByName())
      .setFinalizedAt(patientTestDetailDto.getFinalizedAt())
      .setPrintedCount(patientTestDetailDto.getPrintedCount())
      .setPrintedBy(patientTestDetailDto.getPrintedBy())
      .setPrintedByName(patientTestDetailDto.getPrintedByName())
      .setPrintedAt(patientTestDetailDto.getPrintedAt())
      .setReportNcId(patientTestDetailDto.getReportNcId())
      .setComment(patientTestDetailDto.getComment())
      .setReportReceivedBy(patientTestDetailDto.getReportReceivedBy())
      .setReportReceivedByName(patientTestDetailDto.getReportReceivedByName())
      .setReportReceivedAt(patientTestDetailDto.getReportReceivedAt())
      .setReportDeliveredBy(patientTestDetailDto.getReportDeliveredBy())
      .setReportDeliveredByName(patientTestDetailDto.getReportDeliveredByName())
      .setReportDeliveredAt(patientTestDetailDto.getReportDeliveredAt());
  }


  public static PatientTestDetailDto toPatientTestDetailDto(PatientTestDetail patientTestDetail) {
    return new PatientTestDetailDto()
      .setId(patientTestDetail.getId())
      .setPatientTestId(patientTestDetail.getPatientTestId())
      .setInvoiceDetailId(patientTestDetail.getInvoiceDetailId())
      .setTestItemId(patientTestDetail.getTestItemId())
      .setTestItemName(patientTestDetail.getTestItemName())
      .setTestItemCode(patientTestDetail.getTestItemCode())
      .setTestSampleId(patientTestDetail.getTestSampleId())
      .setTestSampleName(patientTestDetail.getTestSampleName())
      .setTestSampleContainerId(patientTestDetail.getTestSampleContainerId())
      .setAutoApproved(patientTestDetail.getAutoApproved())
      .setStatus(patientTestDetail.getStatus())
      .setDepartmentId(patientTestDetail.getDepartmentId())
      .setDepartmentName(patientTestDetail.getDepartmentName())
      .setCanceled(patientTestDetail.getCanceled())
      .setCanceledBy(patientTestDetail.getCanceledBy())
      .setCanceledByName(patientTestDetail.getCanceledByName())
      .setCollectedAt(patientTestDetail.getCollectedAt())
      .setReceivedBy(patientTestDetail.getReceivedBy())
      .setReceivedByName(patientTestDetail.getReceivedByName())
      .setReceivedAt(patientTestDetail.getReceivedAt())
      .setPreparedBy(patientTestDetail.getPreparedBy())
      .setPreparedByName(patientTestDetail.getPreparedByName())
      .setPreparedAt(patientTestDetail.getPreparedAt())
      .setVerifiedBy(patientTestDetail.getVerifiedBy())
      .setVerifiedByName(patientTestDetail.getVerifiedByName())
      .setVerifiedAt(patientTestDetail.getVerifiedAt())
      .setFinalizedBy(patientTestDetail.getFinalizedBy())
      .setFinalizedByName(patientTestDetail.getFinalizedByName())
      .setFinalizedAt(patientTestDetail.getFinalizedAt())
      .setPrintedCount(patientTestDetail.getPrintedCount())
      .setPrintedBy(patientTestDetail.getPrintedBy())
      .setPrintedByName(patientTestDetail.getPrintedByName())
      .setPrintedAt(patientTestDetail.getPrintedAt())
      .setReportReceivedBy(patientTestDetail.getReportReceivedBy())
      .setReportReceivedByName(patientTestDetail.getReportReceivedByName())
      .setReportReceivedAt(patientTestDetail.getReportReceivedAt())
      .setReportDeliveredBy(patientTestDetail.getReportDeliveredBy())
      .setReportDeliveredByName(patientTestDetail.getReportDeliveredByName())
      .setReportNcId(patientTestDetail.getReportNcId())
      .setComment(patientTestDetail.getComment())
      .setInterpretation(patientTestDetail.getInterpretation())
      .setReportDeliveredAt(patientTestDetail.getReportDeliveredAt());
  }


}
