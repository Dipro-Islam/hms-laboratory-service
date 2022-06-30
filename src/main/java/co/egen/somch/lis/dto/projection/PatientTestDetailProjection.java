package co.egen.somch.lis.dto.projection;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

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
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    protected LocalDateTime dob;
    private String testName;
    private String testItemId;
    private String departmentName;
    private String departmentId;
    private String specimen;
    private String testSampleId;
    private String containerName;
    private String containerId;
    private Integer status;
    private String patientId;
    private String gender;
    private String patientName;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime invoiceDate;
    private Integer urgentFlag;
    private Integer urgentReportTime;
    private Integer normalReportTime;
    private String barcode;
    private String sampleCollectionId;
    private String testItemCode;

    @QueryProjection
    public PatientTestDetailProjection(String id, String patientTestId, String invoiceNo, String invoiceId, String prescriptionId, String admissionId, String patientId, String testName, String testItemId, String departmentName, String departmentId, String specimen, String testSampleId, String containerName, String containerId, Integer status, String gender, LocalDateTime dob, String patientName, LocalDateTime invoiceDate, Integer urgentFlag, Integer urgentReportTime, Integer normalReportTime, String barcode, String sampleCollectionId, String testItemCode) {
        this.id = id;
        this.patientTestId = patientTestId;
        this.invoiceNo = invoiceNo;
        this.invoiceId = invoiceId;
        this.prescriptionId = prescriptionId;
        this.admissionId = admissionId;
        this.patientId = patientId;
        this.testName = testName;
        this.testItemId = testItemId;
        this.departmentName = departmentName;
        this.departmentId = departmentId;
        this.specimen = specimen;
        this.testSampleId = testSampleId;
        this.containerName = containerName;
        this.containerId = containerId;
        this.status = status;
        this.gender = gender;
        this.dob = dob;
        this.patientName = patientName;
        this.invoiceDate = invoiceDate;
        this.urgentFlag = urgentFlag;
        this.urgentReportTime= urgentReportTime;
        this.normalReportTime = normalReportTime;
        this.barcode = barcode;
        this.sampleCollectionId = sampleCollectionId;
        this.testItemCode = testItemCode;
    }

    @QueryProjection
    public PatientTestDetailProjection(String invoiceNo, String invoiceId, String prescriptionId, String admissionId, String patientId, String testName, String testItemId, String departmentName, String departmentId, String specimen, String testSampleId, String containerName, String containerId, Integer status, String gender, LocalDateTime dob, String patientName, LocalDateTime invoiceDate) {
        this.invoiceNo = invoiceNo;
        this.invoiceId = invoiceId;
        this.prescriptionId = prescriptionId;
        this.admissionId = admissionId;
        this.patientId = patientId;
        this.testName = testName;
        this.testItemId = testItemId;
        this.departmentName = departmentName;
        this.departmentId = departmentId;
        this.specimen = specimen;
        this.testSampleId = testSampleId;
        this.containerName = containerName;
        this.containerId = containerId;
        this.status = status;
        this.gender = gender;
        this.dob = dob;
        this.patientName = patientName;
        this.invoiceDate = invoiceDate;
    }
}
