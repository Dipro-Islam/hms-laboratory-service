package co.egen.somch.lis.projection;


import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.enums.ReportTemplateEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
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
  private Boolean patientTestDetailCanceled;
  private String testItemId;
  private String testItemName;
  private String testItemDepartmentName;
  private String testItemDepartmentId;
  private Boolean testItemReportGroup;
  private String sampleCollectionId;
  private String sampleCollectionBarcodeUid;
  private ReportTemplateEnum reportTemplateEnum;
  private String patientTestDetailsCreatedAt;
  private String wardId;
  private String wardName;
  private String bedId;
  private String bedName;


  @QueryProjection
  public ResultEntryProjection(String patientTestId, String patientTestPatientNcId, String patientTestPatientName, String patientTestAdmissionNcId, String patientTestInvoiceNcId, String patientTestPrescriptionNcId, String patientTestDetailId, PathologyStatusEnum patientTestDetailStatus, String patientTestDetailReportNcId, Boolean patientTestDetailCanceled, String testItemId, String testItemName, String testItemDepartmentName, String testItemDepartmentId, Boolean testItemReportGroup, String sampleCollectionId, String sampleCollectionBarcodeUid, ReportTemplateEnum reportTemplateEnum, String patientTestDetailsCreatedAt, String wardId, String wardName, String bedId, String bedName) {
    this.patientTestId = patientTestId;
    this.patientTestPatientNcId = patientTestPatientNcId;
    this.patientTestPatientName = patientTestPatientName;
    this.patientTestAdmissionNcId = patientTestAdmissionNcId;
    this.patientTestInvoiceNcId = patientTestInvoiceNcId;
    this.patientTestPrescriptionNcId = patientTestPrescriptionNcId;
    this.patientTestDetailId = patientTestDetailId;
    this.patientTestDetailStatus = patientTestDetailStatus;
    this.patientTestDetailReportNcId = patientTestDetailReportNcId;
    this.patientTestDetailCanceled = patientTestDetailCanceled;
    this.testItemId = testItemId;
    this.testItemName = testItemName;
    this.testItemDepartmentName = testItemDepartmentName;
    this.testItemDepartmentId = testItemDepartmentId;
    this.testItemReportGroup = testItemReportGroup;
    this.sampleCollectionId = sampleCollectionId;
    this.sampleCollectionBarcodeUid = sampleCollectionBarcodeUid;
    this.reportTemplateEnum = reportTemplateEnum;
    this.patientTestDetailsCreatedAt = patientTestDetailsCreatedAt;
    this.wardId = wardId;
    this.wardName = wardName;
    this.bedId = bedId;
    this.bedName = bedName;
  }
}
