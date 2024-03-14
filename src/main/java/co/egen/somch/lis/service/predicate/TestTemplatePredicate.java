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
        if (null != testTemplateSearchDto.getGlobalSearchText() && StringUtils.isNotBlank(testTemplateSearchDto.getGlobalSearchText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.or(qTestTemplate.templateName.containsIgnoreCase(testTemplateSearchDto.getGlobalSearchText()))
                    .or(qTestTemplate.reportTitle.containsIgnoreCase(testTemplateSearchDto.getGlobalSearchText()));
            b.and(storeBB);
        } else {
            if (null != testTemplateSearchDto.getTemplateName() && StringUtils.isNotBlank(testTemplateSearchDto.getTemplateName())) {
                BooleanBuilder storeBB = new BooleanBuilder();
                storeBB.and(qTestTemplate.templateName.containsIgnoreCase(testTemplateSearchDto.getTemplateName()));
                b.and(storeBB);
            }
            if (null != testTemplateSearchDto.getReportTitle() && StringUtils.isNotBlank(testTemplateSearchDto.getReportTitle())) {
                BooleanBuilder storeBB = new BooleanBuilder();
                storeBB.and(qTestTemplate.reportTitle.containsIgnoreCase(testTemplateSearchDto.getReportTitle()));
                b.and(storeBB);
            }
        }
        return b;
    }

    public static Predicate findParent() {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qTestTemplate.reportTemplateEnumKey.isNull());
        return booleanBuilder;
    }

    public static Predicate findParentByEnabled() {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qTestTemplate.reportTemplateEnumKey.isNull());
        booleanBuilder.and(qTestTemplate.enabled.eq(true));
        return booleanBuilder;
    }

}
