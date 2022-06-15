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
    private String specimen;
    private String containerName;
    private String containerId;

    @QueryProjection
    public PatientTestDetailProjection(String id, String invoiceNo, String prescriptionId, String admissionId,String testName, String testItemId, String departmentName, String specimen, String containerName, String containerId) {
        this.id = id;
        this.invoiceNo = invoiceNo;
        this.prescriptionId = prescriptionId;
        this.admissionId = admissionId;
        this.testName = testName;
        this.testItemId = testItemId;
        this.departmentName = departmentName;
        this.specimen = specimen;
        this.containerName = containerName;
        this.containerId = containerId;
    }

    @QueryProjection
    public PatientTestDetailProjection(String invoiceNo, String prescriptionId, String admissionId, String testName, String testItemId, String departmentName, String specimen, String containerName, String containerId) {
        this.invoiceNo = invoiceNo;
        this.prescriptionId = prescriptionId;
        this.admissionId = admissionId;
        this.testName = testName;
        this.testItemId = testItemId;
        this.departmentName = departmentName;
        this.specimen = specimen;
        this.containerName = containerName;
        this.containerId = containerId;
    }
}
