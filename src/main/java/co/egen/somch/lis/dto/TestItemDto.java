package co.egen.somch.lis.dto;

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
public class TestItemDto {

    private String id;
    private String itemId;
    private String code;
    private String name;
    private Double rate;
    private String departmentId;
    private String departmentName;
    private TestSampleDto testSampleDto;
    private String sampleId;
    private String sampleName;
    private TestSampleContainerDto testSampleContainerDto;
    private String sampleContainerId;
    private String sampleContainerName;
    private TestTemplateDto testTemplateDto;
    private String testTemplateId;
    private String testTemplateName;
    private Integer normalReportTime;
    private Integer urgentReportTime;
    private Boolean enabled;
    private Integer reportGroup;
    private Integer laboratoryInd;
    private Integer pathologyInd;
    private Integer bloodBankInd;
    private String subTemplateId;
    @Enumerated(EnumType.STRING)
    private ReportTemplateEnum reportTemplateEnumKey;
    private List<TestItemAttributeDto> testItemAttributeDtoList;
    private List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtoList;
    private List<PatientTestDetailDto> patientTestDetailDtoList;
    private List<PatientTestResultDto> patientTestResultDtoList;
}
