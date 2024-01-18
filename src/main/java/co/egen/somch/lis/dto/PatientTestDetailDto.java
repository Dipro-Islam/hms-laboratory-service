package co.egen.somch.lis.dto;

import co.egen.somch.common.enums.registration_service.DepartmentTypeEnum;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.request_dto.SearchDto;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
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
    private String testItemCode;

    private TestSampleDto testSampleDto;

    private String testSampleId;
    private String testSampleName;

    private TestSampleContainerDto testSampleContainerDto;

    private String testSampleContainerId;

    private Boolean autoApproved = true;

    //(0=pending, 1=sample_collection, 2=sample_received, 3=result entry, 4=report verified, 5= report finalized, 6= report addendum, 7=report_printed, 8=report_delivered)
    private PathologyStatusEnum status;

    private Boolean canceled;

    private String canceledBy;

    private String canceledByName;

    private LocalDateTime canceledAt;

    private SampleCollectionDto sampleCollectionDto;

    private String sampleCollectionId;

    private String prescriptionInvestigationId;

    private Integer collectedCount;

    private String collectedBy;

    private String collectedByName;

    private LocalDateTime collectedAt;

    private String receivedBy;

    private String receivedByName;

    private LocalDateTime receivedAt;

    private String preparedBy;

    private String preparedByName;

    private LocalDateTime preparedAt;

    private String verifiedBy;

    private String verifiedByName;

    private LocalDateTime verifiedAt;

    private String finalizedBy;

    private String finalizedByName;

    private LocalDateTime finalizedAt;

    private Integer printedCount;

    private String printedBy;

    private String printedByName;

    private LocalDateTime printedAt;

    private String reportReceivedBy;

    private String reportReceivedByName;

    private LocalDateTime reportReceivedAt;

    private String reportDeliveredBy;

    private String reportDeliveredByName;

    private LocalDateTime reportDeliveredAt;

    private String departmentId;

    private String departmentName;

    private Boolean urgentFlag;

    private String donorRegistrationId;
    private String donorRegistrationName;

    private List<PatientTestResultDto> patientTestResultDtoList;

    private String interpretation;

    private String comment;
    private String testMethod;

    private Boolean addendumStatus;

    private String reportNcId;
    private Integer generateType;
    private String reportText;
    private String prescriptionId;
    private String prescriptionNcId;

    private String doctorId;
    private DepartmentTypeEnum departmentInd;
    private String doctorName;

    List<ResourceWiseAccessEnum> resourceWiseAccessEnumList;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    protected LocalDateTime createdDate;
}
