package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.SampleCollectionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientDetailsSearchRadiologyDto {
    private String patientId;
    private String prescriptionId;
    private String admissionId;
    private String departmentName;
    private String invoiceNo;
    private SampleCollectionStatus status;
    private String dateFrom;
    private String dateTo;
    private String admissionNcId;
    private String contactNo;
    private String departmentType;
    private String invoiceDate;
    private String invoiceNcId;
    private String patientNcId;
    private LocalDateTime printedAt;
    private String reportNcId;
    private String prescriptionNcId;
    private String departmentId;
}
