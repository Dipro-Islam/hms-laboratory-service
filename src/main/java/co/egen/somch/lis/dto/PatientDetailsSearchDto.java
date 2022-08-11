package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.PathologyStatusEnum;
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
    private PathologyStatusEnum status;
    private String fromDate;
    private String toDate;
}
