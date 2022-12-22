package co.egen.somch.lis.projection;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class PatientTestDetailProjection {
    private String id;
    private String patientTestId;
    private String invoiceNo;
    private String invoiceId;
    private String prescriptionId;
    private String admissionId;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    protected LocalDate dob;
    private String testName;
    private String testItemId;
    private String departmentName;
    private String departmentId;
    private String specimen;
    private String testSampleId;
    private String containerName;
    private String containerId;
    private Integer status;
    private Integer canceled;
    private String patientId;
    private String gender;
    private String patientName;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime invoiceDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deliveryDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finalizationDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime verifiedDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime collectedDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime preparedDate;
    private String collectedBy;
    private Integer urgentFlag;
    private Integer urgentReportTime;
    private Integer normalReportTime;
    private String barcode;
    private String sampleCollectionId;
    private String testItemCode;

    private String interpretation;
    private String comments;
    private String testMethod;
    private String finalizedBy;
    private String verifiedBy;
    private String preparedBy;

    @QueryProjection
    public PatientTestDetailProjection(String id, String patientTestId, String invoiceNo, String invoiceId, String prescriptionId, String admissionId, LocalDate dob, String testName, String testItemId, String departmentName, String departmentId, String specimen, String testSampleId, String containerName, String containerId, Integer status, String patientId, String gender, String patientName, LocalDateTime invoiceDate, LocalDateTime deliveryDate, LocalDateTime finalizationDate, Integer urgentFlag, Integer urgentReportTime, Integer normalReportTime, String barcode, String sampleCollectionId, String testItemCode, LocalDateTime collectedDate, String collectedBy,
                                       String interpretation, String comments, String testMethod,
                                       String finalizedBy, String verifiedBy, String preparedBy, LocalDateTime preparedDate, LocalDateTime verifiedDate, Integer canceled) {
        this.id = id;
        this.patientTestId = patientTestId;
        this.invoiceNo = invoiceNo;
        this.invoiceId = invoiceId;
        this.prescriptionId = prescriptionId;
        this.admissionId = admissionId;
        this.dob = dob;
        this.testName = testName;
        this.testItemId = testItemId;
        this.departmentName = departmentName;
        this.departmentId = departmentId;
        this.specimen = specimen;
        this.testSampleId = testSampleId;
        this.containerName = containerName;
        this.containerId = containerId;
        this.status = status;
        this.patientId = patientId;
        this.gender = gender;
        this.patientName = patientName;
        this.invoiceDate = invoiceDate;
        this.deliveryDate = deliveryDate;
        this.finalizationDate = finalizationDate;
        this.urgentFlag = urgentFlag;
        this.urgentReportTime = urgentReportTime;
        this.normalReportTime = normalReportTime;
        this.barcode = barcode;
        this.sampleCollectionId = sampleCollectionId;
        this.testItemCode = testItemCode;
        this.collectedDate = collectedDate;
        this.collectedBy = collectedBy;
        this.interpretation = interpretation;
        this.comments = comments;
        this.testMethod = testMethod;
        this.verifiedBy = verifiedBy;
        this.finalizedBy = finalizedBy;
        this.preparedBy = preparedBy;
        this.preparedDate = preparedDate;
        this.verifiedDate = verifiedDate;
        this.canceled = canceled;


    }


    @QueryProjection

    public PatientTestDetailProjection(String patientTestId, String invoiceNo, String invoiceId, String prescriptionId, String admissionId, LocalDate dob, String testName, String testItemId, String departmentName, String departmentId, String specimen, String testSampleId, String containerName, String containerId, Integer status, String patientId, String gender, String patientName, LocalDateTime invoiceDate, LocalDateTime deliveryDate, LocalDateTime finalizationDate, Integer urgentFlag, Integer urgentReportTime, Integer normalReportTime, String barcode, String sampleCollectionId, String testItemCode, Integer canceled) {
        this.patientTestId = patientTestId;
        this.invoiceNo = invoiceNo;
        this.invoiceId = invoiceId;
        this.prescriptionId = prescriptionId;
        this.admissionId = admissionId;
        this.dob = dob;
        this.testName = testName;
        this.testItemId = testItemId;
        this.departmentName = departmentName;
        this.departmentId = departmentId;
        this.specimen = specimen;
        this.testSampleId = testSampleId;
        this.containerName = containerName;
        this.containerId = containerId;
        this.status = status;
        this.patientId = patientId;
        this.gender = gender;
        this.patientName = patientName;
        this.invoiceDate = invoiceDate;
        this.deliveryDate = deliveryDate;
        this.finalizationDate = finalizationDate;
        this.urgentFlag = urgentFlag;
        this.urgentReportTime = urgentReportTime;
        this.normalReportTime = normalReportTime;
        this.barcode = barcode;
        this.sampleCollectionId = sampleCollectionId;
        this.testItemCode = testItemCode;
        this.canceled = canceled;
    }
}
