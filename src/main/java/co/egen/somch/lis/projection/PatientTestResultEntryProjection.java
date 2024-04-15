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
@NoArgsConstructor
//todo naming convention EntityProp list PatientTestInvoiceId
public class PatientTestResultEntryProjection {

    private String patientTestResultEntryId;
    private Integer attributeSerialNo;
    private String attributeGroupName;
    private String attributeName;
    private String unit;
    private String normalRange;
    private String result;
    private String result1;
    private String result2;
    private String result3;
    private Boolean showInd;
    private String testName;
    private String itemId;
    private String patientTestDetailId;

    @QueryProjection
    public PatientTestResultEntryProjection(String patientTestResultEntryId, Integer attributeSerialNo, String attributeGroupName, String attributeName, String unit,
                                            String normalRange, String result, String result1,
                                            String result2, String result3, Boolean showInd, String testName, String itemId, String patientTestDetailId) {
        this.patientTestResultEntryId = patientTestResultEntryId;
        this.attributeSerialNo=attributeSerialNo;
        this.attributeGroupName = attributeGroupName;
        this.attributeName = attributeName;
        this.unit = unit;
        this.normalRange = normalRange;
        this.result = result;
        this.result1 = result1;
        this.result2 = result2;
        this.result3 = result3;
        this.showInd = showInd;
        this.testName = testName;
        this.itemId = itemId;
        this.patientTestDetailId = patientTestDetailId;
    }
}
