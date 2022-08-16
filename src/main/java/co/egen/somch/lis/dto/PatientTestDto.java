package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class PatientTestDto extends SearchDto {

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

    private String invoiceId;

    private String invoiceNcId;

    private LocalDateTime invoiceDate;

    private String age;

    private String departmentName;

    private String sampleName;

    private LocalDateTime receivedAt;

    private LocalDateTime collectedAt;

    private LocalDateTime finalizedAt;

    List<PatientTestDetailDto> patientTestDetailDtoList;
}
