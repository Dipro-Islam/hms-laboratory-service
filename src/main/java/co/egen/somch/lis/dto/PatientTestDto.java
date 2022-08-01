package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class PatientTestDto extends SearchDto {

    private String id;

    private String patientId;

    private String patientNcId;

    private String patientName;

    private String genderId;

    private String genderName;

    private LocalDateTime dob;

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
