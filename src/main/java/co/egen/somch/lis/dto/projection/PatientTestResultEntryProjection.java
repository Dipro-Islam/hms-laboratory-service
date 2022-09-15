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
public class PatientTestResultEntryProjection {
    String id;
    String attributeGroupName;
    String attributeName;
    String unit;
    String normalRange;
    String result;
    String result1;
    String result2;
    String result3;
    Integer showInd;
    String testName;

    String patientTestDetailId;

    @QueryProjection

    public PatientTestResultEntryProjection(String id, String attributeGroupName, String attributeName, String unit, String normalRange, String result, String result1, String result2, String result3, Integer showInd, String testName, String patientTestDetailId) {
        this.id = id;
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
        this.patientTestDetailId = patientTestDetailId;
    }
}
