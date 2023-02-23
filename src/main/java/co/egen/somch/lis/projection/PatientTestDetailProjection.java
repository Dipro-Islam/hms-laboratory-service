package co.egen.somch.lis.projection;

import co.egen.somch.lis.enums.PathologyStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Accessors(chain = true)
@NoArgsConstructor
public class PatientTestDetailProjection {

  private String patientTestId;
  private String patientTestPatientNcId;
  private String patientTestGenderId;
  private String patientTestGenderName;
  private String patientTestPatientName;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime patientTestInvoiceDate;
  private String patientTestInvoiceNcId;
  private String patientTestInvoiceId;
  private String patientTestPrescriptionNcId;
  private String patientTestAdmissionNcId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate patientTestDob;

  private String patientTestDetailId;
  private PathologyStatusEnum patientTestDetailStatus;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime patientTestDetailReportDeliveredAt;
  private Boolean patientTestDetailUrgentFlag;
  private String patientTestDetailInterpretation;
  private String patientTestDetailComment;
  private String patientTestDetailTestMethod;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime patientTestDetailCollectedAt;
  private String patientTestDetailCollectedBy;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime patientTestDetailPreparedAt;
  private String patientTestDetailPreparedBy;
  private String patientTestDetailPreparedByName;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime patientTestDetailVerifiedAt;
  private String patientTestDetailVerifiedBy;
  private String patientTestDetailVerifiedByName;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime patientTestDetailFinalizedAt;
  private String patientTestDetailFinalizedBy;
  private String patientTestDetailFinalizedByName;
  private Boolean patientTestDetailCanceled;

  private String testItemId;
  private String testItemCode;
  private String testItemName;
  private String testItemDepartmentId;
  private String testItemDepartmentName;
  private String testItemTestSampleId;
  private String testItemTestSampleName;
  private String testItemSampleContainerId;
  private String testItemSampleContainerName;
  private Integer testItemUrgentReportTime;
  private Integer testItemNormalReportTime;

  private String testSampleId;
  private String testSampleSampleName;

  private String testSampleContainerId;
  private String testSampleContainerSampleContainerName;

  private String sampleCollectionId;
  private String sampleCollectionBarcodeUid;


  @QueryProjection

  public PatientTestDetailProjection(String patientTestId, String patientTestPatientNcId, String patientTestGenderId, String patientTestGenderName,
                                     String patientTestPatientName, LocalDateTime patientTestInvoiceDate, String patientTestInvoiceNcId,
                                     String patientTestInvoiceId, String patientTestPrescriptionNcId, String patientTestAdmissionNcId,
                                     LocalDate patientTestDob, String patientTestDetailId, PathologyStatusEnum patientTestDetailStatus,
                                     LocalDateTime patientTestDetailReportDeliveredAt, Boolean patientTestDetailUrgentFlag, String patientTestDetailInterpretation,
                                     String patientTestDetailComment, String patientTestDetailTestMethod, LocalDateTime patientTestDetailCollectedAt, String patientTestDetailCollectedBy,
                                     LocalDateTime patientTestDetailPreparedAt, String patientTestDetailPreparedBy,String patientTestDetailPreparedByName,
                                     LocalDateTime patientTestDetailVerifiedAt, String patientTestDetailVerifiedBy,  String patientTestDetailVerifiedByName,
                                     LocalDateTime patientTestDetailFinalizedAt, String patientTestDetailFinalizedBy,String patientTestDetailFinalizedByName,
                                     Boolean patientTestDetailCanceled, String testItemId, String testItemCode, String testItemName,
                                     String testItemDepartmentId, String testItemDepartmentName, String testItemTestSampleId, String testItemTestSampleName,
                                     String testItemSampleContainerId, String testItemSampleContainerName, Integer testItemUrgentReportTime,
                                     Integer testItemNormalReportTime, String testSampleId, String testSampleSampleName, String testSampleContainerId,
                                     String testSampleContainerSampleContainerName, String sampleCollectionId, String sampleCollectionBarcodeUid) {
    this.patientTestId = patientTestId;
    this.patientTestPatientNcId = patientTestPatientNcId;
    this.patientTestGenderId = patientTestGenderId;
    this.patientTestGenderName = patientTestGenderName;
    this.patientTestPatientName = patientTestPatientName;
    this.patientTestInvoiceDate = patientTestInvoiceDate;
    this.patientTestInvoiceNcId = patientTestInvoiceNcId;
    this.patientTestInvoiceId = patientTestInvoiceId;
    this.patientTestPrescriptionNcId = patientTestPrescriptionNcId;
    this.patientTestAdmissionNcId = patientTestAdmissionNcId;
    this.patientTestDob = patientTestDob;
    this.patientTestDetailId = patientTestDetailId;
    this.patientTestDetailStatus = patientTestDetailStatus;
    this.patientTestDetailReportDeliveredAt = patientTestDetailReportDeliveredAt;
    this.patientTestDetailUrgentFlag = patientTestDetailUrgentFlag;
    this.patientTestDetailInterpretation = patientTestDetailInterpretation;
    this.patientTestDetailComment = patientTestDetailComment;
    this.patientTestDetailTestMethod = patientTestDetailTestMethod;
    this.patientTestDetailCollectedAt = patientTestDetailCollectedAt;
    this.patientTestDetailCollectedBy = patientTestDetailCollectedBy;
    this.patientTestDetailPreparedAt = patientTestDetailPreparedAt;
    this.patientTestDetailPreparedBy = patientTestDetailPreparedBy;
    this.patientTestDetailPreparedByName = patientTestDetailPreparedByName;
    this.patientTestDetailVerifiedAt = patientTestDetailVerifiedAt;
    this.patientTestDetailVerifiedBy = patientTestDetailVerifiedBy;
    this.patientTestDetailVerifiedByName = patientTestDetailVerifiedByName;
    this.patientTestDetailFinalizedAt = patientTestDetailFinalizedAt;
    this.patientTestDetailFinalizedBy = patientTestDetailFinalizedBy;
    this.patientTestDetailFinalizedByName = patientTestDetailFinalizedByName;
    this.patientTestDetailCanceled = patientTestDetailCanceled;
    this.testItemId = testItemId;
    this.testItemCode = testItemCode;
    this.testItemName = testItemName;
    this.testItemDepartmentId = testItemDepartmentId;
    this.testItemDepartmentName = testItemDepartmentName;
    this.testItemTestSampleId = testItemTestSampleId;
    this.testItemTestSampleName = testItemTestSampleName;
    this.testItemSampleContainerId = testItemSampleContainerId;
    this.testItemSampleContainerName = testItemSampleContainerName;
    this.testItemUrgentReportTime = testItemUrgentReportTime;
    this.testItemNormalReportTime = testItemNormalReportTime;
    this.testSampleId = testSampleId;
    this.testSampleSampleName = testSampleSampleName;
    this.testSampleContainerId = testSampleContainerId;
    this.testSampleContainerSampleContainerName = testSampleContainerSampleContainerName;
    this.sampleCollectionId = sampleCollectionId;
    this.sampleCollectionBarcodeUid = sampleCollectionBarcodeUid;
  }
}
