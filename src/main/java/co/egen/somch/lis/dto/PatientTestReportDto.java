package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class PatientTestReportDto extends PatientTestDto {

    private String departmentName;

    private String sampleName;

    private Date receivedAt;

    private Date collectedAt;

    private Date finalizedAt;

    private String invoiceDateStr;

    private String receivedAtStr;

    private String collectedAtStr;

    private String finalizedAtStr;

    private String finalizedByName;

    private String verifiedByName;

    private String signatory;
    private String verifiedBySignatory;

    private String testItemName;

    private String reportNcId;

    private String comments;

    private String interpretation;

    private String testMethod;

    private Boolean duplicate;

    private String analyzerInformation;
    private String referredByDoctorName;

    private MicrobiologyReportObjDto microbiologyResult;
}
