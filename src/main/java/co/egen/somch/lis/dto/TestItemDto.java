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
    private String code;
    private String name;
    private Double rate;

    private String departmentId;
    private String departmentName;

    private TestSampleDto testSampleDto;
    private String testSampleId;
    private String testSampleName;

    private TestSampleContainerDto testSampleContainerDto;
    private String sampleContainerId;
    private String sampleContainerName;

    private TestTemplateDto testTemplateDto;
    private String testTemplateId;
    private String testTemplateName;

    @Enumerated(EnumType.STRING)
    private ReportTemplateEnum reportTemplateEnumKey;

    private Integer normalReportTime;
    private Integer urgentReportTime;

    private Boolean reportGroup;
    private Boolean laboratoryInd;
    private Boolean pathologyInd;
    private Boolean bloodBankInd;

    private Long serialNo;


    private List<TestItemAttributeDto> testItemAttributeDtoList;
    private List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtoList;
    private List<PatientTestDetailDto> patientTestDetailDtoList;
    private List<PatientTestResultDto> patientTestResultDtoList;

    private Boolean enabled;
}
