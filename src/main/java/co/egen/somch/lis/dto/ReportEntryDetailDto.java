package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ReportEntryDetailDto {

    private String id;
    private String departmentName;
    private String testAttributeId;
    private String testAttributeName;
    private String patientNcId;
    private String patientName;
    private String genderName;
    private String patientAge;
    private String invoiceNcId;
    private String prescriptionNcId;
    private String admissionNcId;
    private String barcodeNcId;
    private String reportText;
    private Integer status;
    private String preparedBy;
    private String preparedByName;
    private String verifiedBy;
    private String verifiedByName;
    private String finalizedBy;
    private String finalizedByName;
    private List<co.egen.somch.common.dto.registration_service.EmployeeDto> verifiedByList;
    private List<co.egen.somch.common.dto.registration_service.EmployeeDto> finalizedByList;
}
