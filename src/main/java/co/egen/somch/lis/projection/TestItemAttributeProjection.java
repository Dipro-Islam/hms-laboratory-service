package co.egen.somch.lis.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@NoArgsConstructor
public class TestItemAttributeProjection {
    private String id;
    private String testItemId;
    private Integer attributeSerialNo;
    private String attributeName;
    private Integer attributeGroupSerialNo;
    private String attributeGroupId;

    private String attributeGroupName;

    private Integer groupSequence;
    private String defaultValue;
    private String resultUnit;
    private String normalRange;
    private Integer showInd;
    private Integer hidePermanent;
    private Boolean enabled;
    private Integer graphInd;

    private String measurementUnit;

    @QueryProjection
    public TestItemAttributeProjection(String testItemId, Integer attributeSerialNo, String attributeName, Integer attributeGroupSerialNo, String attributeGroupId, String defaultValue, String resultUnit, String normalRange, Integer showInd, Integer hidePermanent, Boolean enabled, String measurementUnit) {
        this.testItemId = testItemId;
        this.attributeSerialNo = attributeSerialNo;
        this.attributeName = attributeName;
        this.attributeGroupSerialNo = attributeGroupSerialNo;
        this.attributeGroupId = attributeGroupId;
        this.defaultValue = defaultValue;
        this.resultUnit = resultUnit;
        this.normalRange = normalRange;
        this.showInd = showInd;
        this.hidePermanent = hidePermanent;
        this.enabled = enabled;
        this.measurementUnit = measurementUnit;
    }

    @QueryProjection
    public TestItemAttributeProjection(String id, String testItemId, Integer attributeSerialNo, String attributeName, Integer attributeGroupSerialNo, String attributeGroupId, String defaultValue, String resultUnit, String normalRange, Integer showInd, Integer hidePermanent, Boolean enabled, String measurementUnit) {
        this.id = id;
        this.testItemId = testItemId;
        this.attributeSerialNo = attributeSerialNo;
        this.attributeName = attributeName;
        this.attributeGroupSerialNo = attributeGroupSerialNo;
        this.attributeGroupId = attributeGroupId;
        this.defaultValue = defaultValue;
        this.resultUnit = resultUnit;
        this.normalRange = normalRange;
        this.showInd = showInd;
        this.hidePermanent = hidePermanent;
        this.enabled = enabled;
        this.measurementUnit = measurementUnit;
    }

    @QueryProjection
    public TestItemAttributeProjection(String id, String testItemId, Integer attributeSerialNo, String attributeName, Integer attributeGroupSerialNo, String attributeGroupId, String defaultValue, String resultUnit, String normalRange, Integer showInd, Integer hidePermanent, Boolean enabled, String attributeGroupName, Integer groupSequence, Integer graphInd, String measurementUnit) {
        this.id = id;
        this.testItemId = testItemId;
        this.attributeSerialNo = attributeSerialNo;
        this.attributeName = attributeName;
        this.attributeGroupSerialNo = attributeGroupSerialNo;
        this.attributeGroupId = attributeGroupId;
        this.defaultValue = defaultValue;
        this.resultUnit = resultUnit;
        this.normalRange = normalRange;
        this.showInd = showInd;
        this.hidePermanent = hidePermanent;
        this.enabled = enabled;
        this.attributeGroupName = attributeGroupName;
        this.groupSequence = groupSequence;
        this.graphInd = graphInd;
        this.measurementUnit = measurementUnit;
    }
}
