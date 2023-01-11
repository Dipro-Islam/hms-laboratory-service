package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.enums.ReportTemplateEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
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

    @Enumerated(EnumType.STRING)
    private ReportTemplateEnum reportTemplateEnumKey;

    private String parentName;
    private List<TestItemDto> testItemList;
    private List<PatientTestResultDto> patientTestResultList;
    private Boolean enabled;
}
