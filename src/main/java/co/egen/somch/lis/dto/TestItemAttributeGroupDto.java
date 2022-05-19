package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.TestItemAttribute;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestItemAttributeGroupDto {

    private String id;
    private String attributeGroupName;
    private List<TestItemAttribute> TestItemAttributeList;
    private List<PatientTestResult> PatientTestResultList;
}
