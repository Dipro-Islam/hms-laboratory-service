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
    Integer showInd;

    @QueryProjection
    public PatientTestResultEntryProjection(String attributeGroupName, String attributeName, String unit, String normalRange, String result, Integer showInd) {
        this.attributeGroupName = attributeGroupName;
        this.attributeName = attributeName;
        this.unit = unit;
        this.normalRange = normalRange;
        this.result = result;
        this.showInd = showInd;
    }

    @QueryProjection
    public PatientTestResultEntryProjection(String id, String attributeGroupName, String attributeName, String unit, String normalRange, String result, Integer showInd) {
        this.id = id;
        this.attributeGroupName = attributeGroupName;
        this.attributeName = attributeName;
        this.unit = unit;
        this.normalRange = normalRange;
        this.result = result;
        this.showInd = showInd;
    }
}
