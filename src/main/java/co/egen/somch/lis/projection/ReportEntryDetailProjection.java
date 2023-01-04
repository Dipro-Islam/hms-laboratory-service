package co.egen.somch.lis.projection;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class ReportEntryDetailProjection {
    String id;
    String departmentName;
    String testItemId;
    String itemName;
    String patientNcId;
    String patientName;
    String genderName;
    String patientAge;
    String invoiceNcId;
    String prescriptionNcId;
    String admissionNcId;
    String barcodeNcId;
    String reportText;
    PathologyStatusEnum status;
    String preparedBy;
    String preparedByName;
    String verifiedBy;
    String verifiedByName;
    String finalizedBy;
    String finalizedByName;
    List<EmployeeDto> verifiedByList;
    LocalDate dob;
    List<co.egen.somch.common.dto.registration_service.EmployeeDto> finalizedByList;

    @QueryProjection
    public ReportEntryDetailProjection(String id, String departmentName, String testItemId, String itemName, String patientNcId, String patientName, String genderName, LocalDate dob, String invoiceNcId, String prescriptionNcId, String admissionNcId, String barcodeNcId, String reportText, PathologyStatusEnum status, String preparedBy, String verifiedBy, String finalizedBy) {
        this.id = id;
        this.departmentName = departmentName;
        this.testItemId = testItemId;
        this.itemName = itemName;
        this.patientNcId = patientNcId;
        this.patientName = patientName;
        this.genderName = genderName;
        this.dob = dob;
        this.invoiceNcId = invoiceNcId;
        this.prescriptionNcId = prescriptionNcId;
        this.admissionNcId = admissionNcId;
        this.barcodeNcId = barcodeNcId;
        this.reportText = reportText;
        this.status = status;
        this.preparedBy = preparedBy;
        this.verifiedBy = verifiedBy;
        this.finalizedBy = finalizedBy;
    }
}
