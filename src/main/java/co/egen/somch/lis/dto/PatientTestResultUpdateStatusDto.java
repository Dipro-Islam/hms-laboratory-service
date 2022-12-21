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
    String patientTestDetailId;
    PathologyStatusEnum sampleCollectionStatus;
    String verifiedByEmployeeId;
    String finalizeByEmployeeId;
    String preparedByEmployeeId;
    String receivedByEmployeeId;
    String reportDeliveredByEmployeeId;
    String reportPrintByEmployeeId;
    String reportGroup;
    String departmentId;
    String reportUUID;
}