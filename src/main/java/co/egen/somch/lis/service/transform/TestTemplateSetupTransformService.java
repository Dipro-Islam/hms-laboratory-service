package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestTemplateDto;
import co.egen.somch.lis.entity.TestTemplate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class TestTemplateSetupTransformService {
    public static TestTemplateDto toTestTemplateDto(TestTemplate testTemplate, TestTemplateDto testTemplateDto) {
        return testTemplateDto.setId(testTemplate.getId())
                .setTemplateName(testTemplate.getTemplateName())
//                .setInterpretation(testTemplate.getInterpretation())
//                .setResultEntryForm(testTemplate.getResultEntryForm())
                .setTemplateDescription(testTemplate.getTemplateDescription())
//                .setReportPrintFile(testTemplate.getReportPrintFile())
                .setReportTitle(testTemplate.getReportTitle())
//                .setTestMethod(testTemplate.getTestMethod())
//                .setReportComment(testTemplate.getReportComment())
                .setReportTemplateEnumKey(testTemplate.getReportTemplateEnumKey())
                .setEnabled(testTemplate.getEnabled());
    }

    public static TestTemplate toTestTemplate(TestTemplate testTemplate, TestTemplateDto testTemplateDto) {
        return testTemplate.setId(testTemplateDto.getId())
                .setTemplateName(testTemplateDto.getTemplateName())
//                .setInterpretation(testTemplateDto.getInterpretation())
//                .setResultEntryForm(testTemplateDto.getResultEntryForm())
                .setTemplateDescription(testTemplateDto.getTemplateDescription())
//                .setReportPrintFile(testTemplateDto.getReportPrintFile())
                .setReportTitle(testTemplateDto.getReportTitle())
//                .setTestMethod(testTemplateDto.getTestMethod())
//                .setReportComment(testTemplateDto.getReportComment())
                .setReportTemplateEnumKey(testTemplateDto.getReportTemplateEnumKey());
    }

    public static List<TestTemplateDto> toTestTemplateDtoList(List<TestTemplate> testTemplateList, List<TestTemplateDto> testTemplateDtoList) {
        testTemplateList.forEach(testSampleContainer -> {
            testTemplateDtoList.add(toTestTemplateDto(testSampleContainer, new TestTemplateDto()));
        });
        return testTemplateDtoList;
    }

    public static Page<TestTemplateDto> toTestSampleDtoPage(Page<TestTemplate> testTemplatePage, Pageable pageable) {
        List<TestTemplateDto> testTemplateDtoList = new ArrayList<>();
        return new PageImpl<>(toTestTemplateDtoList(testTemplatePage.getContent(), testTemplateDtoList), pageable, testTemplatePage.getTotalElements());
    }
}
