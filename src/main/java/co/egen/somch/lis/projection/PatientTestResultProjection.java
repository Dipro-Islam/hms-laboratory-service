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
public class PatientTestResultProjection {
  private String patientTestResultId;
  private String patientTestDetailId;
  private String testTemplateId;
  private String testItemId;
  private String testItemAttributeId;
  private Integer attributeSerialNo;
  private String attributeName;
  private Integer attributeGroupSerialNo;
  private String attributeGroupId;
  private String testResult;
  private String lisTestResult;
  private String resultUnit;
  private String normalRange;
  private String testMethod;
  private String interpretation;
  private String reportComment;
  private Boolean showInd;
  private Integer hideResultInd;


  @QueryProjection
  public PatientTestResultProjection(String patientTestResultId, String patientTestDetailId, String testTemplateId, String testItemId, String testItemAttributeId, Integer attributeSerialNo, String attributeName, Integer attributeGroupSerialNo, String attributeGroupId, String testResult, String lisTestResult, String resultUnit, String normalRange, String testMethod, String interpretation, String reportComment, Integer showInd, Integer hideResultInd) {
    this.patientTestResultId = patientTestResultId;
    this.patientTestDetailId = patientTestDetailId;
    this.testTemplateId = testTemplateId;
    this.testItemId = testItemId;
    this.testItemAttributeId = testItemAttributeId;
    this.attributeSerialNo = attributeSerialNo;
    this.attributeName = attributeName;
    this.attributeGroupSerialNo = attributeGroupSerialNo;
    this.attributeGroupId = attributeGroupId;
    this.testResult = testResult;
    this.lisTestResult = lisTestResult;
    this.resultUnit = resultUnit;
    this.normalRange = normalRange;
    this.testMethod = testMethod;
    this.interpretation = interpretation;
    this.reportComment = reportComment;
  }

  @QueryProjection
  public PatientTestResultProjection(String patientTestDetailId, String testItemId,
                                     String testItemAttributeId, Integer attributeSerialNo, String attributeName,
                                     String attributeGroupId, Integer attributeGroupSerialNo,
                                     String resultUnit, String normalRange,Boolean showInd) {
    this.patientTestDetailId = patientTestDetailId;
    this.testItemId = testItemId;
    this.testItemAttributeId = testItemAttributeId;
    this.attributeSerialNo = attributeSerialNo;
    this.attributeName = attributeName;
    this.attributeGroupId = attributeGroupId;
    this.attributeGroupSerialNo = attributeGroupSerialNo;
    this.resultUnit = resultUnit;
    this.normalRange = normalRange;
    this.showInd = showInd;
  }
}
