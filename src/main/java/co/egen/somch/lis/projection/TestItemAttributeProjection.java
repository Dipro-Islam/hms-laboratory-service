package co.egen.somch.lis.projection;

import com.querydsl.core.annotations.QueryProjection;

public class TestItemAttributeProjection {
    private String id;
    private String testItemId;
    private Integer attributeSerialNo;
    private String attributeName;
    private Integer attributeGroupSerialNo;
    private String attributeGroupId;
    private String defaultValue;
    private String resultUnit;
    private String normalRange;
    private Integer showInd;
    private Integer hideResultInd;


    @QueryProjection
    public TestItemAttributeProjection(String testItemId, Integer attributeSerialNo, String attributeName, Integer attributeGroupSerialNo, String attributeGroupId, String defaultValue, String resultUnit, String normalRange, Integer showInd, Integer hideResultInd) {
        this.testItemId = testItemId;
        this.attributeSerialNo = attributeSerialNo;
        this.attributeName = attributeName;
        this.attributeGroupSerialNo = attributeGroupSerialNo;
        this.attributeGroupId = attributeGroupId;
        this.defaultValue = defaultValue;
        this.resultUnit = resultUnit;
        this.normalRange = normalRange;
        this.showInd = showInd;
        this.hideResultInd = hideResultInd;
    }

    @QueryProjection
    public TestItemAttributeProjection(String id, String testItemId, Integer attributeSerialNo, String attributeName, Integer attributeGroupSerialNo, String attributeGroupId, String defaultValue, String resultUnit, String normalRange, Integer showInd, Integer hideResultInd) {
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
        this.hideResultInd = hideResultInd;
    }
}
