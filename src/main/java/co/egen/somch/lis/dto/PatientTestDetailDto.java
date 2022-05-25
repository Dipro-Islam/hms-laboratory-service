package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.SampleCollection;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestSampleContainer;
import co.egen.somch.lis.entity.TestSampleSetup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientTestDetailDto {

    private String id;
    private String prescriptionId;
    private String admissionId;
    private String invoiceId;
    private String invoiceUid;
    private String invoiceDetailId;
    private TestItem testItem;
    private String testItemId;
    private TestSampleSetup testSampleSetup;
    private String sampleId;
    private TestSampleContainer testSampleContainer;
    private String sampleContainerId;

    //(0=pending, 1=appointed, 2=appointment canceled, 3=image captured, 4=report prepared, 5=report verified, 6= report finalized, 7= report addendum)
    private String status;
    private String canceledBy;
    private LocalDateTime canceledAt;
    private SampleCollection sampleCollection;
    private String sampleCollectionId;
    private Integer collectedCount;
    private String collectedBy;
    private LocalDateTime collectedAt;
    private String receivedBy;
    private LocalDateTime receivedAt;
    private String preparedBy;
    private LocalDateTime preparedAt;
    private String verifiedBy;
    private LocalDateTime verifiedAt;
    private String finalizedBy;
    private LocalDateTime finalizedAt;
    private Integer printedCount;
    private String printedBy;
    private LocalDateTime printedAt;
    private String reportReceivedBy;
    private LocalDateTime reportReceivedAt;
    private String reportDeliveredBy;
    private LocalDateTime reportDeliveredAt;
    private List<PatientTestResult> patientTestResultList;
}
