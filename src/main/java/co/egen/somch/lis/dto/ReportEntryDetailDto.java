package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.PathologyStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ReportEntryDetailDto {

    private String id;
    private String departmentName;
    private String testItemId;
    private String itemName;
    private String patientNcId;
    private String patientName;
    private String genderName;
    private String patientAge;
    private String invoiceNcId;
    private String prescriptionNcId;
    private String admissionNcId;
    private String barcodeNcId;
    private String reportText;
    private PathologyStatusEnum status;
    private String preparedBy;
    private String preparedByName;
    private String verifiedBy;
    private String verifiedByName;
    private String finalizedBy;
    private String finalizedByName;
    private List<co.egen.somch.common.dto.registration_service.EmployeeDto> verifiedByList;
    private List<co.egen.somch.common.dto.registration_service.EmployeeDto> finalizedByList;
}
