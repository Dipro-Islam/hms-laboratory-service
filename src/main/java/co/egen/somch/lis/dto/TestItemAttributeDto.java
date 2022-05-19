package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestItemAttributeGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestItemAttributeDto {

    private String id;
    private TestItem testItem;
    private String testItemId;
    private Integer attributeSerialNo;
    private String attributeName;
    private Integer attributeGroupSerialNo;
    private TestItemAttributeGroup testItemAttributeGroup;
    private String attributeGroupId;
    private String defaultValue;
    private String resultUnit;
    private String normalRange;
    private Integer showInd;
    private Integer hideResultInd;
    private List<PatientTestResult> patientTestResultList;
}
