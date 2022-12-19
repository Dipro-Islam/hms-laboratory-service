package co.egen.somch.lis.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ReportDto {

    //Report Title
    //---------------------
    private String hospitalName;
    private String hospitalAddress;
    private String hospitalLogo;
    private String reportTitle;

    //Report Header
    //---------------------
    private String invoiceNcId;
    private String reportNcId;
    private String prescriptionNcId;
    private String admissionNcId;
    private String patientBed;
    private String patientNcId;
    private String patientName;
    private String genderName;
    private String age;
    private String testName;
    private String refDoctor;

    //Report Body
    //---------------------
    private String reportText;

    //Report Header
    //---------------------
    private String preparedByName;
    private String verifiedByName;
    private String finalizedByName;
    private boolean includeHeaderFooter=true;

}
