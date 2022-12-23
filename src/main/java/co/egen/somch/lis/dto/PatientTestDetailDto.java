package co.egen.somch.lis.dto;

import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.lis.request_dto.SearchDto;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientTestDetailDto extends SearchDto {

    private String id;

    private PatientTestDto patientTestDto;

    private String patientTestId;

    private String invoiceDetailId;

    private TestItemDto testItemDto;

    private String testItemId;

    private String testItemName;

    private TestSampleDto testSampleDto;

    private String sampleId;

    private TestSampleContainerDto testSampleContainerDto;

    private String sampleContainerId;

    private Boolean autoApproved = true;

    //(0=pending, 1=sample_collection, 2=sample_received, 3=result entry, 4=report verified, 5= report finalized, 6= report addendum, 7=report_printed, 8=report_delivered)
    private Integer status;

    private Integer canceled;

    private String canceledBy;

    private LocalDateTime canceledAt;

    private SampleCollectionDto sampleCollectionDto;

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

    private List<PatientTestResultDto> patientTestResultDtoList;

    private String barcode;

    private String reportUUID;
    private String departmentInd;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    protected LocalDateTime startDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    protected LocalDateTime endDate;
    private String departmentId;
    private Integer urgentFlag;
    private String patientNcId;
    private String prescriptionNcId;
    private String admissionNcId;
    private String invoiceNcId;

    private String fromDate;
    private String toDate;

    private String comment;

    private String interpretation;

    private List<String> departmentList;

    List<ResourceWiseAccessEnum> resourceWiseAccessEnumList;
}
