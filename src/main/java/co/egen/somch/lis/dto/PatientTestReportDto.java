package co.egen.somch.lis.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;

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

    private String donorRegistrationId;
    private String donorRegistrationName;

    private String analyzerInformation;
    private String referredByDoctorName;

    private String wardId;
    private String wardName;

    private String bedId;
    private String bedName;

    private MicrobiologyReportObjDto microbiologyResult;
}
