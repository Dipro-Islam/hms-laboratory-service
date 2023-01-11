package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.PathologyStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PatientTestResultUpdateStatusDto {

    private String patientTestDetailId;
    private PathologyStatusEnum sampleCollectionStatus;
    private String verifiedByEmployeeId;
    private String finalizeByEmployeeId;
    private String preparedByEmployeeId;
    private String receivedByEmployeeId;
    private String reportDeliveredByEmployeeId;
    private String reportPrintByEmployeeId;
    private Boolean reportGroup;
    private String departmentId;
    private String reportNcId;

}