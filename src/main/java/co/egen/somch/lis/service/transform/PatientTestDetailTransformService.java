package co.egen.somch.lis.service.transform;

import co.egen.somch.common.utill.AgeUtil;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.ReportEntryDetailDto;
import co.egen.somch.lis.entity.PatientTestDetail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientTestDetailTransformService {
    public static PatientTestDetailDto toPatientTestDetailDto(PatientTestDetail patientTestDetail, PatientTestDetailDto patientTestDetailDto) {
        return patientTestDetailDto.setId(patientTestDetail.getId())
                .setPatientTestId(patientTestDetail.getPatientTestId())
                .setInvoiceDetailId(patientTestDetail.getInvoiceDetailId())
                .setTestItemId(patientTestDetail.getTestItemId())
                .setSampleId(patientTestDetail.getSampleId())
                .setSampleContainerId(patientTestDetail.getSampleContainerId())
                .setAutoApproved(patientTestDetail.getAutoApproved())
                .setStatus(patientTestDetail.getStatus())
                .setCanceled(patientTestDetail.getCanceled())
                .setCanceledBy(patientTestDetail.getCanceledBy())
                .setCollectedAt(patientTestDetail.getCollectedAt())
                .setReceivedBy(patientTestDetail.getReceivedBy())
                .setReceivedAt(patientTestDetail.getReceivedAt())
                .setPreparedBy(patientTestDetail.getPreparedBy())
                .setPreparedAt(patientTestDetail.getPreparedAt())
                .setVerifiedBy(patientTestDetail.getVerifiedBy())
                .setVerifiedAt(patientTestDetail.getVerifiedAt())
                .setFinalizedBy(patientTestDetail.getFinalizedBy())
                .setFinalizedAt(patientTestDetail.getFinalizedAt())
                .setPrintedCount(patientTestDetail.getPrintedCount())
                .setPrintedBy(patientTestDetail.getPrintedBy())
                .setPrintedAt(patientTestDetail.getPrintedAt())
                .setReportReceivedBy(patientTestDetail.getReportReceivedBy())
                .setReportReceivedAt(patientTestDetail.getReportReceivedAt())
                .setReportDeliveredBy(patientTestDetail.getReportDeliveredBy())
                .setReportUUID(patientTestDetail.getReportUUID())
                .setComment(patientTestDetail.getComment())
                .setInterpretation(patientTestDetail.getInterpretation())
                .setReportDeliveredAt(patientTestDetail.getReportDeliveredAt());
    }

    public static PatientTestDetail toPatientTestDetail(PatientTestDetailDto patientTestDetailDto, PatientTestDetail patientTestDetail) {
        return patientTestDetail.setId(patientTestDetailDto.getId())
                .setPatientTestId(patientTestDetailDto.getPatientTestId())
                .setInvoiceDetailId(patientTestDetailDto.getInvoiceDetailId())
                .setTestItemId(patientTestDetailDto.getTestItemId())
                .setSampleId(patientTestDetailDto.getSampleId())
                .setSampleContainerId(patientTestDetailDto.getSampleContainerId())
                .setAutoApproved(patientTestDetailDto.getAutoApproved())
                .setStatus(patientTestDetailDto.getStatus())
                .setCanceled(patientTestDetailDto.getCanceled())
                .setCanceledBy(patientTestDetailDto.getCanceledBy())
                .setCollectedAt(patientTestDetailDto.getCollectedAt())
                .setReceivedBy(patientTestDetailDto.getReceivedBy())
                .setReceivedAt(patientTestDetailDto.getReceivedAt())
                .setPreparedBy(patientTestDetailDto.getPreparedBy())
                .setPreparedAt(patientTestDetailDto.getPreparedAt())
                .setVerifiedBy(patientTestDetailDto.getVerifiedBy())
                .setVerifiedAt(patientTestDetailDto.getVerifiedAt())
                .setFinalizedBy(patientTestDetailDto.getFinalizedBy())
                .setFinalizedAt(patientTestDetailDto.getFinalizedAt())
                .setPrintedCount(patientTestDetailDto.getPrintedCount())
                .setPrintedBy(patientTestDetailDto.getPrintedBy())
                .setPrintedAt(patientTestDetailDto.getPrintedAt())
                .setReportUUID(patientTestDetailDto.getReportUUID())
                .setComment(patientTestDetailDto.getComment())
                .setReportReceivedBy(patientTestDetailDto.getReportReceivedBy())
                .setReportReceivedAt(patientTestDetailDto.getReportReceivedAt())
                .setReportDeliveredBy(patientTestDetailDto.getReportDeliveredBy())
                .setReportDeliveredAt(patientTestDetailDto.getReportDeliveredAt());
    }

    public static ReportEntryDetailDto toReportEntryDetailDto(PatientTestDetail entity, ReportEntryDetailDto dto) {
        return dto.setId(entity.getId())
                .setDepartmentName(entity.getTestItem().getDepartmentName())
                .setTestItemId(entity.getTestItemId())
                .setItemName(entity.getTestItem().getItemName())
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
                .setVerifiedBy(entity.getVerifiedBy())
                .setFinalizedBy(entity.getFinalizedBy());
    }


    public static List<PatientTestDetailDto> toPatientTestDetailDtoList(List<PatientTestDetail> patientTestDetails, List<PatientTestDetailDto> patientTestDetailDtoList) {
        patientTestDetails.forEach(patientTestDetail -> patientTestDetailDtoList.add(toPatientTestDetailDto(patientTestDetail, new PatientTestDetailDto())));
        return patientTestDetailDtoList;
    }

    public static Page<PatientTestDetailDto> toPatientTestDetailDtoPage(Page<PatientTestDetail> patientTestDetailPage, Pageable pageable) {
        List<PatientTestDetailDto> patientTestDetailDtoList = new ArrayList<>();
        return new PageImpl<>(toPatientTestDetailDtoList(patientTestDetailPage.getContent(), patientTestDetailDtoList), pageable, patientTestDetailPage.getTotalElements());
    }

}
