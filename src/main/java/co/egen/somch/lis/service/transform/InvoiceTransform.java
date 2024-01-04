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
                .admissionNcId(invoiceDto.getAdmissionNcId())

                .wardId(invoiceDto.getWardId())
                .wardName(invoiceDto.getWardName())
                .bedId(invoiceDto.getBedId())
                .bedName(invoiceDto.getBedName())

                .invoiceId(invoiceDto.getId())
                .invoiceNcId(invoiceDto.getInvoiceNcId())
                .invoiceCreationSourceKey(invoiceDto.getInvoiceCreationSource())
                .invoiceDate(invoiceDto.getInvoiceDate())
                .contactNo(invoiceDto.getContactNumber())
                .doctorId(null)
                .doctorName(null)
                .bloodGroupId(invoiceDto.getBloodGroupId())
                .bloodGroupName(invoiceDto.getBloodGroupName())
//                .doctorId(StringUtils.isNotBlank(invoiceDto.getInvoiceDetailDtoList().get(0).getDoctorId())
//                        ? invoiceDto.getInvoiceDetailDtoList().get(0).getDoctorId() : null)
//                .doctorName(StringUtils.isNotBlank(invoiceDto.getInvoiceDetailDtoList().get(0).getDoctorName())
//                        ? invoiceDto.getInvoiceDetailDtoList().get(0).getDoctorName() : null)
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
            InvoiceDto invoiceDto, InvoiceDetailDto invoiceDetailDto, PatientTest patientTest, PathologyStatusEnum pathologyStatusEnum) {
        return PatientTestDetail.builder()
                .patientTest(patientTest)
                .invoiceDetailId(invoiceDetailDto.getId())
                .testItem(new TestItem().setId(invoiceDetailDto.getTestId()))
                .testItemName(invoiceDetailDto.getTestName())
                .testItemCode(invoiceDetailDto.getTestCode())
                .prescriptionId(invoiceDetailDto.getPrescriptionId())

                .prescriptionNcId(invoiceDetailDto.getPrescriptionNcId())
                .departmentId(invoiceDetailDto.getDepartmentId())
                .departmentName(invoiceDetailDto.getDepartmentName())
                .autoApproved(invoiceDetailDto.getApprovedIndicator())
                .donorRegistrationId(invoiceDetailDto.getDonorRegistrationId())
                .donorRegistrationName(invoiceDetailDto.getDonorRegistrationName())
                .prescribedById(invoiceDetailDto.getPrescribedById())
                .prescribedByName(invoiceDetailDto.getPrescribedByName())
                .canceled(false)
                .status(pathologyStatusEnum)
                .prescriptionInvestigationId(invoiceDetailDto.getReferenceId())
                .build();
    }


}
