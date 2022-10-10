package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.AnalyzerAttributeAligning;
import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.PatientTestResult;
import co.egen.somch.lis.entity.TestItemAttribute;
import co.egen.somch.lis.entity.TestSample;
import co.egen.somch.lis.entity.TestSampleContainer;
import co.egen.somch.lis.entity.TestTemplate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestItemDto {

    private String id;
    private String itemId;
    private String testItemCode;
    private String itemName;
    private Double testItemRate;
    private String departmentId;
    private String departmentName;
    private TestSampleDto testSampleDto;
    private String sampleId;
    private TestSampleContainerDto testSampleContainerDto;
    private String sampleContainerId;
    private TestTemplateDto testTemplateDto;
    private String testTemplateId;
    private Integer normalReportTime;
    private Integer urgentReportTime;
    private String sampleCollectionNote;
    private List<TestItemAttributeDto> testItemAttributeDtoList;
    private List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtoList;
    private List<PatientTestDetailDto> patientTestDetailDtoList;
    private List<PatientTestResultDto> patientTestResultDtoList;
}
