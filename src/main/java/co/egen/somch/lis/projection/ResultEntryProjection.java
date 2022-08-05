package co.egen.somch.lis.projection;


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
public class ResultEntryProjection {
    private String id;
    private String patientId;
    private String patientName;
    private String admissionId;
    private String invoiceNo;
    private String testName;
    private String departmentName;
    private String analyzerName;
    private String prescriptionId;
    private Integer status;
    private Integer generateType;

    @QueryProjection
    public ResultEntryProjection(String patientId, String patientName, String admissionId, String invoiceNo, String testName, String departmentName, String analyzerName, String prescriptionId, Integer status, Integer generateType) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.admissionId = admissionId;
        this.invoiceNo = invoiceNo;
        this.testName = testName;
        this.departmentName = departmentName;
        this.analyzerName = analyzerName;
        this.prescriptionId = prescriptionId;
        this.status = status;
        this.generateType = generateType;
    }


    @QueryProjection
    public ResultEntryProjection(String id, String patientId, String patientName, String admissionId, String invoiceNo, String testName, String departmentName, String analyzerName, String prescriptionId, Integer status, Integer generateType) {
        this.id = id;
        this.patientId = patientId;
        this.patientName = patientName;
        this.admissionId = admissionId;
        this.invoiceNo = invoiceNo;
        this.testName = testName;
        this.departmentName = departmentName;
        this.analyzerName = analyzerName;
        this.prescriptionId = prescriptionId;
        this.status = status;
        this.generateType = generateType;
    }
}
