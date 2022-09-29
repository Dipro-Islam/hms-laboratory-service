package co.egen.somch.lis.dto;

import co.egen.somch.lis.projection.MicrobiologyReportObjProjection;
import co.egen.somch.lis.request_dto.SearchDto;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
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

    private Date receivedAt;

    private Date collectedAt;

    private Date finalizedAt;

    private String receivedAtStr;

    private String collectedAtStr;

    private String finalizedAtStr;

    private String finalizedByName;

    private String signatory;

    private String testItemName;

    private String reportUUID;

    List<PatientTestDetailDto> patientTestDetailDtoList;

    MicrobiologyReportObjProjection microbiologyResult;
}
