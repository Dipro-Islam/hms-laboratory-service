package co.egen.somch.lis.dto;

import co.egen.somch.common.enums.billing_service.InvoiceCreationSource;
import co.egen.somch.lis.request_dto.SearchDto;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class    PatientTestDto extends SearchDto {

    private String id;

    private String patientId;

    private String patientNcId;

    private String patientName;

    private String genderId;

    private String genderName;

    private LocalDate dob;

    private String prescriptionId;

    private String prescriptionNcId;

    private String admissionId;

    private String admissionNcId;

    private String wardId;
    private String wardName;

    private String bedId;
    private String bedName;

    private String invoiceId;

    private String invoiceNcId;

    @Enumerated(EnumType.STRING)
    private InvoiceCreationSource invoiceCreationSourceKey;

    private LocalDateTime invoiceDate;
    private String contactNo;
    private String doctorId;
    private String doctorName;
    private String bloodGroupId;
    private String bloodGroupName;
    private List<PatientTestDetailDto> patientTestDetailDtoList;
    private String age;
}
