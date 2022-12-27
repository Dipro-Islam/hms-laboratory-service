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
    private String templateName; // todo change column and property name to subTemplateName
    private String templateDescription; //todo change column and property name to subTemplateDescription
    private String resultEntryForm; //todo remove this property
    private String reportPrintFile; //todo remove this property
    private String reportTitle; //todo change column and property name to subTemplateTitle
    private String testMethod; //todo remove this property
    private String interpretation; //todo remove this property
    private String reportComment; //todo remove this property
    private String parentId; //todo change column and property name to templateEnumKey
    private String parentName; //todo remove this property
    private List<TestItem> testItemList;
    private List<PatientTestResult> patientTestResultList;
    private Boolean enabled;
    //todo remove this property
}
