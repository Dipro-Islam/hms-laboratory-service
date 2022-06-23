package co.egen.somch.lis.dto.projection;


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
public class PatientTestDetailProjection {
    private String id;
    private String invoiceNo;
    private String prescriptionId;
    private String admissionId;
    private String testName;
    private String testItemId;
    private String departmentName;
    private String departmentId;
    private String specimen;
    private String testSampleId;
    private String containerName;
    private String containerId;
    private Integer status;

    @QueryProjection
    public PatientTestDetailProjection(String id, String invoiceNo, String prescriptionId, String admissionId,String testName, String testItemId, String departmentName, String departmentId, String specimen, String testSampleId, String containerName, String containerId, Integer status) {
        this.id = id;
        this.invoiceNo = invoiceNo;
        this.prescriptionId = prescriptionId;
        this.admissionId = admissionId;
        this.testName = testName;
        this.testItemId = testItemId;
        this.departmentName = departmentName;
        this.departmentId = departmentId;
        this.specimen = specimen;
        this.testSampleId = testSampleId;
        this.containerName = containerName;
        this.containerId = containerId;
        this.status = status;
    }

    @QueryProjection
    public PatientTestDetailProjection(String invoiceNo, String prescriptionId, String admissionId, String testName, String testItemId, String departmentName, String departmentId, String specimen,String testSampleId, String containerName, String containerId, Integer status) {
        this.invoiceNo = invoiceNo;
        this.prescriptionId = prescriptionId;
        this.admissionId = admissionId;
        this.testName = testName;
        this.testItemId = testItemId;
        this.departmentName = departmentName;
        this.departmentId = departmentId;
        this.specimen = specimen;
        this.testSampleId = testSampleId;
        this.containerName = containerName;
        this.containerId = containerId;
        this.status = status;
    }
}
