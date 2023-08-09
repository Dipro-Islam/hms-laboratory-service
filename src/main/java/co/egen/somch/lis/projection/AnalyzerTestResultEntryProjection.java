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
public class AnalyzerTestResultEntryProjection {

  private String patientTestDetailId;
  private String analyzerId;
  private String itemId;
  private String testItemAttributeId;
  private Integer attributeSerialNo;
  private String attributeName;
  private String attributeGroupId;
  private Integer attributeGroupSerialNo;
  private String attributeGroupName;
  private String originalResult;
  private String result;
  private String unit;
  private String normalRange;
  private Boolean showInd;

  @QueryProjection
  public AnalyzerTestResultEntryProjection(String patientTestDetailId, String analyzerId, String itemId,
                                           String testItemAttributeId, Integer attributeSerialNo, String attributeName,
                                           String attributeGroupId, Integer attributeGroupSerialNo,
                                           String attributeGroupName, String originalResult, String result, String unit,
                                           String normalRange, Boolean showInd) {
    this.patientTestDetailId = patientTestDetailId;
    this.analyzerId = analyzerId;
    this.itemId = itemId;
    this.testItemAttributeId = testItemAttributeId;
    this.attributeSerialNo = attributeSerialNo;
    this.attributeName = attributeName;
    this.attributeGroupId = attributeGroupId;
    this.attributeGroupSerialNo = attributeGroupSerialNo;
    this.attributeGroupName = attributeGroupName;
    this.originalResult = originalResult;
    this.result = result;
    this.unit = unit;
    this.normalRange = normalRange;
    this.showInd = showInd;
  }
}
