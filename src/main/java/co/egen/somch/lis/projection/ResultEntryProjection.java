package co.egen.somch.lis.projection;


import co.egen.somch.common.enums.registration_service.DepartmentTypeEnum;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
//todo change
public class ResultEntryProjection {

  private String patientTestId;
  private String patientTestPatientNcId;
  private String patientTestPatientName;
  private String patientTestAdmissionNcId;
  private String patientTestInvoiceNcId;
  private String patientTestPrescriptionNcId;
  private String patientTestDetailId;
  private PathologyStatusEnum patientTestDetailStatus;
  private String patientTestDetailReportNcId;
  private DepartmentTypeEnum patientTestDetailDepartmentTypeEnumKey;
  private Boolean patientTestDetailCanceled;
  private String testItemId;
  private String testItemName;
  private String testItemDepartmentName;
  private String testItemDepartmentId;
  private Integer testItemReportGroup;
  private String sampleCollectionId;
  private String sampleCollectionBarcodeUid;


  @QueryProjection

  public ResultEntryProjection(String patientTestId,
                               String patientTestPatientNcId,
                               String patientTestPatientName,
                               String patientTestAdmissionNcId,
                               String patientTestInvoiceNcId,
                               String patientTestPrescriptionNcId,
                               String patientTestDetailId,
                               PathologyStatusEnum patientTestDetailStatus,
                               String patientTestDetailReportNcId,
                               DepartmentTypeEnum patientTestDetailDepartmentTypeEnumKey,
                               Boolean patientTestDetailCanceled,
                               String testItemId,
                               String testItemName,
                               String testItemDepartmentName,
                               String testItemDepartmentId,
                               Integer testItemReportGroup,
                               String sampleCollectionId,
                               String sampleCollectionBarcodeUid) {
    this.patientTestId = patientTestId;
    this.patientTestPatientNcId = patientTestPatientNcId;
    this.patientTestPatientName = patientTestPatientName;
    this.patientTestAdmissionNcId = patientTestAdmissionNcId;
    this.patientTestInvoiceNcId = patientTestInvoiceNcId;
    this.patientTestPrescriptionNcId = patientTestPrescriptionNcId;
    this.patientTestDetailId = patientTestDetailId;
    this.patientTestDetailStatus = patientTestDetailStatus;
    this.patientTestDetailReportNcId = patientTestDetailReportNcId;
    this.patientTestDetailDepartmentTypeEnumKey = patientTestDetailDepartmentTypeEnumKey;
    this.patientTestDetailCanceled = patientTestDetailCanceled;
    this.testItemId = testItemId;
    this.testItemName = testItemName;
    this.testItemDepartmentName = testItemDepartmentName;
    this.testItemDepartmentId = testItemDepartmentId;
    this.testItemReportGroup = testItemReportGroup;
    this.sampleCollectionId = sampleCollectionId;
    this.sampleCollectionBarcodeUid = sampleCollectionBarcodeUid;
  }
}
