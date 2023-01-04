package co.egen.somch.lis.service.transform;


import co.egen.somch.common.dto.billing_service.InvoiceDetailDto;
import co.egen.somch.common.enums.billing_service.InvoiceReferenceType;
import co.egen.somch.lis.dto.InvoiceDto;
import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.stream.Collectors;

public class InvoiceTransform {

    public static PatientTest toPatientTest(InvoiceDto dto, PatientTest entity) {
        return entity.setInvoiceId(dto.getId())
                .setInvoiceNcId(dto.getInvoiceNcId())
                .setInvoiceDate(dto.getInvoiceDate())
                .setPatientId(dto.getPatientId())
                .setPatientNcId(dto.getPatientRegId())
                .setPatientName(dto.getPatientName())
                .setPrescriptionNcId(dto.getPrescriptionNcId())
                .setDob(dto.getDob())
                .setContactNo(dto.getContactNumber())
                .setDoctorId(StringUtils.isNotBlank(dto.getInvoiceDetailList().get(0).getDoctorId())? dto.getInvoiceDetailList().get(0).getDoctorId(): null)
                .setDoctorName(StringUtils.isNotBlank(dto.getInvoiceDetailList().get(0).getDoctorName())? dto.getInvoiceDetailList().get(0).getDoctorName(): null)
                .setGenderId(dto.getGenderId())
                .setGenderName(dto.getGenderName())
                .setBloodGroupId(dto.getBloodGroupId())
                .setBloodGroupName(dto.getBloodGroupName())
                .setAdmissionId(ObjectUtils.isNotEmpty(dto.getReferenceType()) && dto.getReferenceType().equals(InvoiceReferenceType.RADIOLOGY_IPD_PRESCRIPTION.name()) ? dto.getReferenceNumber() : null)
                .setPatientTestDetailList(dto.getInvoiceDetailList().stream().map(invoiceDetailDto -> toPatientTestDetail(invoiceDetailDto, new PatientTestDetail())).collect(Collectors.toList()));
    }

    public static PatientTestDetail toPatientTestDetail(InvoiceDetailDto dto, PatientTestDetail entity) {
        return entity.setInvoiceDetailId(dto.getId())
                .setTestItem(new TestItem().setId(dto.getItemId()))
                .setDepartmentId(dto.getDepartmentId())
                .setReportDeliveredAt(dto.getReportDeliveryDate())
                .setInvoiceDetailId(dto.getId())
                .setAutoApproved(dto.isApprovedIndicator())
                //.setDepartmentInd(dto.getItemReferenceType())
                .setStatus(PathologyStatusEnum.PENDING);
    }
}
