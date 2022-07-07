package co.egen.somch.lis.dto.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@NoArgsConstructor
@Accessors(chain = true)
@Getter
@Setter
public class PatientTestDetailFroResultProjection {
    private String patientTestId;
    private String testItemAttributeId;
    private String invoiceId;
    private String invoiceDtlId;
    private String testItemId;
    private String analyzerId;
    private Integer testItemAttributeSerialNo;
    private String testItemAttributeName;
    private String machineAttribute;
    private String analyzerName;
    private String testItemAttributeUnit;
    private String testGroupId; // attribute_group_id
    private String referenceID;
    private String referenceValue;
    private Integer groupSerialNo;
    private String measurementUnit;
    private String departmentId;
    private String departmentName;
    private Integer urgentReportTime;

    @QueryProjection
    public PatientTestDetailFroResultProjection(String patientTestId, String testItemAttributeId, String invoiceId, String invoiceDtlId, String testItemId, String analyzerId, Integer testItemAttributeSerialNo, String testItemAttributeName, String machineAttribute, String analyzerName, String testItemAttributeUnit, String testGroupId, String referenceID, String referenceValue, Integer groupSerialNo, String measurementUnit, String departmentId, String departmentName, Integer urgentReportTime) {
        this.patientTestId = patientTestId;
        this.testItemAttributeId = testItemAttributeId;
        this.invoiceId = invoiceId;
        this.invoiceDtlId = invoiceDtlId;
        this.testItemId = testItemId;
        this.analyzerId = analyzerId;
        this.testItemAttributeSerialNo = testItemAttributeSerialNo;
        this.testItemAttributeName = testItemAttributeName;
        this.machineAttribute = machineAttribute;
        this.analyzerName = analyzerName;
        this.testItemAttributeUnit = testItemAttributeUnit;
        this.testGroupId = testGroupId;
        this.referenceID = referenceID;
        this.referenceValue = referenceValue;
        this.groupSerialNo = groupSerialNo;
        this.measurementUnit = measurementUnit;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.urgentReportTime = urgentReportTime;
    }
}
