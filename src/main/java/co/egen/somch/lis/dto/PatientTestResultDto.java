package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PatientTestResultDto {

    private String id;
    private PatientTestDetail patientTestDetail;
    private String patientTestDetailId;
    private TestTemplate testTemplate;
    private String testTemplateId;
    private TestItem testItem;
    private String testItemId;
    private TestItemAttribute testItemAttribute;
    private String testItemAttributeId;
    private Integer attributeSerialNo;
    private String attributeName;
    private Integer attributeGroupSerialNo;
    private TestItemAttributeGroup testItemAttributeGroup;
    private String attributeGroupId;
    private String testResult;
    private String lisTestResult;
    private String resultUnit;
    private String normalRange;
    private String testMethod;
    private String interpretation;
    private String reportComment;
    private Integer showInd;
    private Integer hideResultInd;
}
