package co.egen.somch.lis.projection;


import co.egen.somch.lis.enums.PathologyStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class ResultDataForRadiologyReportProjection {
    private String patientTestDetailId;
    private String patientId;
    private String patientName;
    private String admissionId;
    private String invoiceNo;
    private String testName;
    private String departmentName;
    private String analyzerName;
    private String prescriptionId;
    private PathologyStatusEnum status;
    private String admissionNcId;
    private String contactNo;
    private String departmentType;
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDateTime invoiceDate;
    private String invoiceNcId;
    private String patientNcId;
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDateTime printedAt;
    private String reportNcId;

    @QueryProjection
    public ResultDataForRadiologyReportProjection(String patientTestDetailId, String patientId, String patientName, String admissionId, String invoiceNo, String testName, String departmentName, String analyzerName, String prescriptionId, PathologyStatusEnum status, String admissionNcId, String contactNo, String invoiceNcId, String patientNcId, LocalDateTime printedAt, String reportNcId, LocalDateTime invoiceDate) {
        this.patientTestDetailId = patientTestDetailId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.admissionId = admissionId;
        this.invoiceNo = invoiceNo;
        this.testName = testName;
        this.departmentName = departmentName;
        this.analyzerName = analyzerName;
        this.prescriptionId = prescriptionId;
        this.status = status;
        this.admissionNcId = admissionNcId;
        this.contactNo = contactNo;
        this.invoiceNcId = invoiceNcId;
        this.patientNcId = patientNcId;
        this.printedAt = printedAt;
        this.reportNcId = reportNcId;
        this.invoiceDate = invoiceDate;
    }

    @QueryProjection
    public ResultDataForRadiologyReportProjection(String patientTestDetailId, String patientId, String patientName, String admissionId, String invoiceNo, String testName, String departmentName, String analyzerName,
                                                  String prescriptionId, PathologyStatusEnum status, String admissionNcId, String contactNo, String invoiceNcId, String patientNcId,
                                                  LocalDateTime printedAt) {
        this.patientTestDetailId = patientTestDetailId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.admissionId = admissionId;
        this.invoiceNo = invoiceNo;
        this.testName = testName;
        this.departmentName = departmentName;
        this.analyzerName = analyzerName;
        this.prescriptionId = prescriptionId;
        this.status = status;
        this.admissionNcId = admissionNcId;
        this.contactNo = contactNo;
        this.invoiceNcId = invoiceNcId;
        this.patientNcId = patientNcId;
        this.printedAt = printedAt;
    }

    @QueryProjection
    public ResultDataForRadiologyReportProjection(String patientId, String patientName, String admissionId, String invoiceNo, String testName, String departmentName, String analyzerName, String prescriptionId,
                                                  PathologyStatusEnum status, String admissionNcId, String contactNo, String departmentType, LocalDateTime invoiceDate, String invoiceNcId, String patientNcId, LocalDateTime printedAt, String reportNcId) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.admissionId = admissionId;
        this.invoiceNo = invoiceNo;
        this.testName = testName;
        this.departmentName = departmentName;
        this.analyzerName = analyzerName;
        this.prescriptionId = prescriptionId;
        this.status = status;
        this.admissionNcId = admissionNcId;
        this.contactNo = contactNo;
        this.departmentType = departmentType;
        this.invoiceDate = invoiceDate;
        this.invoiceNcId = invoiceNcId;
        this.patientNcId = patientNcId;
        this.printedAt = printedAt;
        this.reportNcId = reportNcId;
    }
}
