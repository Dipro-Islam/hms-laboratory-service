package co.egen.somch.lis.service.transform;

import co.egen.somch.common.dto.billing_service.InvoiceDetailDto;
import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.enums.billing_service.InvoiceCreationSource;
import co.egen.somch.common.enums.registration_service.DepartmentTypeEnum;
import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import org.apache.commons.lang3.StringUtils;
import java.util.List;
import java.util.stream.Collectors;

public class InvoiceTransform {

    public static PatientTest toPatientTest(InvoiceDto invoiceDto) {
        return PatientTest.builder()
                .patientId(invoiceDto.getPatientId())
                .patientNcId(invoiceDto.getPatientRegId())
                .patientName(invoiceDto.getPatientName())
                .genderId(invoiceDto.getGenderId())
                .genderName(invoiceDto.getGenderName())
                .dob(invoiceDto.getDob())
                .prescriptionId(invoiceDto.getPrescriptionId())
                .prescriptionNcId(invoiceDto.getPrescriptionNcId())
                .admissionId(invoiceDto.getAdmissionId())
                .admissionNcId(null)
                .invoiceId(invoiceDto.getId())
                .invoiceNcId(invoiceDto.getInvoiceNcId())
                .invoiceCreationSourceKey(invoiceDto.getInvoiceCreationSource())
                .invoiceDate(invoiceDto.getInvoiceDate())
                .contactNo(invoiceDto.getContactNumber())
                .doctorId(null)
                .doctorName(null)
                .bloodGroupId(invoiceDto.getBloodGroupId())
                .bloodGroupName(invoiceDto.getBloodGroupName())
                .doctorId(StringUtils.isNotBlank(invoiceDto.getInvoiceDetailDtoList().get(0).getDoctorId())
                        ? invoiceDto.getInvoiceDetailDtoList().get(0).getDoctorId() : null)
                .doctorName(StringUtils.isNotBlank(invoiceDto.getInvoiceDetailDtoList().get(0).getDoctorName())
                        ? invoiceDto.getInvoiceDetailDtoList().get(0).getDoctorName() : null)
                .build();
    }

    public static List<PatientTestDetail> toPatientTestDetailList(
            InvoiceDto invoiceDto,
            List<InvoiceDetailDto> invoiceDetailDtoList,
            PatientTest patientTest,
            PathologyStatusEnum pathologyStatusEnum) {
        return invoiceDetailDtoList.parallelStream()
          .map(e -> toPatientTestDetail(invoiceDto, e, patientTest, pathologyStatusEnum))
          .collect(Collectors.toList());
    }

    public static PatientTestDetail toPatientTestDetail(
      InvoiceDto invoiceDto, InvoiceDetailDto invoiceDetailDto, PatientTest patientTest,PathologyStatusEnum pathologyStatusEnum) {
        return PatientTestDetail.builder()
                .patientTest(patientTest)
                .invoiceDetailId(invoiceDetailDto.getId())
                .testItem(new TestItem().setId(invoiceDetailDto.getItemId()))
                .testItemName(invoiceDetailDto.getItemName())
                .testItemCode(invoiceDetailDto.getItemCode())
                .departmentId(invoiceDetailDto.getDepartmentId())
                .departmentName(invoiceDetailDto.getDepartmentName())
                .autoApproved(invoiceDetailDto.isApprovedIndicator())
                .canceled(false)
                .departmentTypeEnumKey(getDepartmentTypeEnum(invoiceDto.getInvoiceCreationSource()))
                .status(pathologyStatusEnum)
                .build();
    }

    public static DepartmentTypeEnum getDepartmentTypeEnum(InvoiceCreationSource invoiceCreationSource) {
        if (
                invoiceCreationSource.equals(InvoiceCreationSource.LABORATORY_OPD) ||
                        invoiceCreationSource.equals(InvoiceCreationSource.LABORATORY_IPD) ||
                        invoiceCreationSource.equals(InvoiceCreationSource.LABORATORY_EMERGENCY) ||
                        invoiceCreationSource.equals(InvoiceCreationSource.LABORATORY_COVID)) {
            return DepartmentTypeEnum.LABORATORY;
        } else if (
                invoiceCreationSource.equals(InvoiceCreationSource.PATHOLOGY_OPD) ||
                        invoiceCreationSource.equals(InvoiceCreationSource.PATHOLOGY_IPD) ||
                        invoiceCreationSource.equals(InvoiceCreationSource.PATHOLOGY_EMERGENCY) ||
                        invoiceCreationSource.equals(InvoiceCreationSource.PATHOLOGY_COVID)) {
            return DepartmentTypeEnum.PATHOLOGY;
        } else if (
                invoiceCreationSource.equals(InvoiceCreationSource.BLOOD_BANK_OPD) ||
                        invoiceCreationSource.equals(InvoiceCreationSource.BLOOD_BANK_IPD) ||
                        invoiceCreationSource.equals(InvoiceCreationSource.BLOOD_BANK_EMERGENCY)) {
            return DepartmentTypeEnum.BLOOD_BANK;
        } else {
            return DepartmentTypeEnum.LABORATORY;
        }
    }


/*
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
                .setDoctorId(StringUtils.isNotBlank(dto.getInvoiceDetailDtoList().get(0).getDoctorId())? dto.getInvoiceDetailList().get(0).getDoctorId(): null)
                .setDoctorName(StringUtils.isNotBlank(dto.getInvoiceDetailDtoList().get(0).getDoctorName())? dto.getInvoiceDetailList().get(0).getDoctorName(): null)
                .setGenderId(dto.getGenderId())
                .setGenderName(dto.getGenderName())
                .setBloodGroupId(dto.getBloodGroupId())
                .setBloodGroupName(dto.getBloodGroupName())
                .setAdmissionId(ObjectUtils.isNotEmpty(dto.getReferenceType()) && dto.getReferenceType().equals(InvoiceReferenceType.RADIOLOGY_IPD_PRESCRIPTION.name()) ? dto.getReferenceNumber() : null)
                .setPatientTestDetailList(dto.getInvoiceDetailDtoList().stream().map(invoiceDetailDto -> toPatientTestDetail(invoiceDetailDto, new PatientTestDetail())).collect(Collectors.toList()));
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
    }*/
}
