package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.TestItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestTemplateDto {

    private String id;
    private String templateName;
    private String templateDescription;
    private String resultEntryForm;
    private String reportPrintFile;
    private String reportTitle;
    private String testMethod;
    private String interpretation;
    private String reportComment;
    private String parentId;
    private String parentName;
    private List<TestItem> testItemList; // todo TestItemDto
    private List<PatientTestResult> patientTestResultList; //todo  PatientTestResultDto
    private Boolean enabled;
}
