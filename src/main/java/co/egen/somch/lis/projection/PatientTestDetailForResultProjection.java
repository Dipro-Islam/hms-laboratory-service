package co.egen.somch.lis.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@NoArgsConstructor
@Accessors(chain = true)
@Getter
@Setter
public class PatientTestDetailForResultProjection {
    private String patientTestId;
    private String testItemAttributeId;
    private String invoiceId;
    private String patientTestDetailInvoiceDetailId;
    private String testItemId;
    private Integer testItemAttributeSerialNo;
    private String attributeGroupId;
    private String testItemAttributeName;
    private String testItemAttributeUnit;
    private String testGroupId; // attribute_group_id
    private String referenceID;
    private String referenceValue;
    private Integer attributeGroupSerialNo;
    private String measurementUnit;
    private String departmentId;
    private String departmentName;
    private Integer urgentReportTime;
    private String patientTestDetailId;
    private String normalRange;
    private String testTemplateId;
    private Boolean showInd;
    private String gender;

    private String attributeGroupName;

    @QueryProjection

    public PatientTestDetailForResultProjection(String patientTestId, String testItemAttributeId, String invoiceId,
                                                String patientTestDetailInvoiceDetailId, String testItemId, Integer testItemAttributeSerialNo,
                                                String attributeGroupId, String testItemAttributeName, String testItemAttributeUnit,
                                                String testGroupId, String referenceID, String referenceValue, Integer attributeGroupSerialNo,
                                                String measurementUnit, String departmentId, String departmentName, Integer urgentReportTime,
                                                String patientTestDetailId, String normalRange, String testTemplateId,
                                                Boolean showInd, String gender, String attributeGroupName) {
        this.patientTestId = patientTestId;
        this.testItemAttributeId = testItemAttributeId;
        this.invoiceId = invoiceId;
        this.patientTestDetailInvoiceDetailId = patientTestDetailInvoiceDetailId;
        this.testItemId = testItemId;
        this.testItemAttributeSerialNo = testItemAttributeSerialNo;
        this.attributeGroupId = attributeGroupId;
        this.testItemAttributeName = testItemAttributeName;
        this.testItemAttributeUnit = testItemAttributeUnit;
        this.testGroupId = testGroupId;
        this.referenceID = referenceID;
        this.referenceValue = referenceValue;
        this.attributeGroupSerialNo = attributeGroupSerialNo;
        this.measurementUnit = measurementUnit;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.urgentReportTime = urgentReportTime;
        this.patientTestDetailId = patientTestDetailId;
        this.normalRange = normalRange;
        this.testTemplateId = testTemplateId;
        this.showInd = showInd;
        this.gender = gender;
        this.attributeGroupName = attributeGroupName;
    }
}
