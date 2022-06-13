package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.SampleCollection;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestSample;
import co.egen.somch.lis.entity.TestSampleContainer;
import co.egen.somch.lis.request_dto.SearchDto;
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
public class PatientTestDetailDto extends SearchDto {

    private String id;

    private PatientTest patientTest;

    private String patientTestId;

    private String invoiceDetailId;

    private TestItem testItem;

    private String testItemId;

    private TestSample testSample;

    private String sampleId;

    private TestSampleContainer testSampleContainer;

    private String sampleContainerId;

    private Boolean autoApproved = true;

    //(0=pending, 1=sample_collection, 2=sample_received, 3=result entry, 4=report verified, 5= report finalized, 6= report addendum, 7=report_printed, 8=report_delivered)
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
