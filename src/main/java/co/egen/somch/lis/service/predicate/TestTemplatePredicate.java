package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.TestTemplateSearchDto;
import co.egen.somch.lis.entity.QTestTemplate;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class TestTemplatePredicate {
    private final static QTestTemplate qTestTemplate = QTestTemplate.testTemplate;

    public static Predicate searchTestTemplate(TestTemplateSearchDto testTemplateSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (testTemplateSearchDto.getTemplateName() != null && StringUtils.isNotBlank(testTemplateSearchDto.getTemplateName())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qTestTemplate.templateName.like("%" + testTemplateSearchDto.getTemplateName() + "%"));
            b.and(storeBB);
        }
        if (testTemplateSearchDto.getReportTitle() != null && StringUtils.isNotBlank(testTemplateSearchDto.getReportTitle())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qTestTemplate.reportTitle.like("%" + testTemplateSearchDto.getReportTitle() + "%"));
            b.and(storeBB);
        }
        if (testTemplateSearchDto.getResultEntryForm() != null && StringUtils.isNotBlank(testTemplateSearchDto.getResultEntryForm())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qTestTemplate.resultEntryForm.like("%" + testTemplateSearchDto.getResultEntryForm() + "%"));
            b.and(storeBB);
        }
        if (testTemplateSearchDto.getReportPrintFile() != null && StringUtils.isNotBlank(testTemplateSearchDto.getReportPrintFile())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qTestTemplate.reportPrintFile.like("%" + testTemplateSearchDto.getReportPrintFile() + "%"));
            b.and(storeBB);
        }
        return b;
    }
}
