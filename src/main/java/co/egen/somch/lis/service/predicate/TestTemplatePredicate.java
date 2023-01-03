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
        //todo use containsIgnoreCase instead like
        if (null != testTemplateSearchDto.getGlobalSearchText() && StringUtils.isNotBlank(testTemplateSearchDto.getGlobalSearchText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.or(qTestTemplate.templateName.containsIgnoreCase(testTemplateSearchDto.getGlobalSearchText()))
                    .or(qTestTemplate.reportTitle.containsIgnoreCase(testTemplateSearchDto.getGlobalSearchText()));
//                    .or(qTestTemplate.resultEntryForm.containsIgnoreCase(testTemplateSearchDto.getGlobalSearchText()))
//                    .or(qTestTemplate.reportPrintFile.like("%" + testTemplateSearchDto.getGlobalSearchText() + "%"));

            b.and(storeBB);
        } else {
            if (null != testTemplateSearchDto.getTemplateName() && StringUtils.isNotBlank(testTemplateSearchDto.getTemplateName())) {
                BooleanBuilder storeBB = new BooleanBuilder();
                storeBB.and(qTestTemplate.templateName.like("%" + testTemplateSearchDto.getTemplateName() + "%"));
                b.and(storeBB);
            }
            if (null != testTemplateSearchDto.getReportTitle() && StringUtils.isNotBlank(testTemplateSearchDto.getReportTitle())) {
                BooleanBuilder storeBB = new BooleanBuilder();
                storeBB.and(qTestTemplate.reportTitle.like("%" + testTemplateSearchDto.getReportTitle() + "%"));
                b.and(storeBB);
            }
            if (null != testTemplateSearchDto.getResultEntryForm() && StringUtils.isNotBlank(testTemplateSearchDto.getResultEntryForm())) {
                BooleanBuilder storeBB = new BooleanBuilder();
//                storeBB.and(qTestTemplate.resultEntryForm.like("%" + testTemplateSearchDto.getResultEntryForm() + "%"));
                b.and(storeBB);
            }
            if (null != testTemplateSearchDto.getReportPrintFile() && StringUtils.isNotBlank(testTemplateSearchDto.getReportPrintFile())) {
                BooleanBuilder storeBB = new BooleanBuilder();
//                storeBB.and(qTestTemplate.reportPrintFile.like("%" + testTemplateSearchDto.getReportPrintFile() + "%"));
                b.and(storeBB);
            }
        }
        return b;
    }

    public static Predicate findParent() {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qTestTemplate.parentId.isNull());
        return booleanBuilder;
    }

    public static Predicate findParentByEnabled() {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qTestTemplate.parentId.isNull());
        booleanBuilder.and(qTestTemplate.enabled.eq(true));
        return booleanBuilder;
    }

}
