package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.SampleCollectionStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class PatientTestResultUpdateStatusDto {
    String patientTestDetailId;
    SampleCollectionStatus sampleCollectionStatus;
    String verifiedByEmployeeId;
    String finalizeByEmployeeId;
    String preparedByEmployeeId;
    String receivedByEmployeeId;
    String reportDeliveredByEmployeeId;
    String reportPrintByEmployeeId;

}