package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.SampleCollectionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientDetailsSearchDto {
    private String patientId;
    private String prescriptionId;
    private String admissionId;
    private String departmentName;
    private String invoiceNo;
    private SampleCollectionStatus status;
    private String fromDate;
    private String toDate;
}
