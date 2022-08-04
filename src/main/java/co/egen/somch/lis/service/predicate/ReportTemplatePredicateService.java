package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.ReportTemplateDetailDto;
import co.egen.somch.lis.entity.QReportTemplate;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class ReportTemplatePredicateService {

    private static final QReportTemplate reportTemplate = QReportTemplate.reportTemplate;

    public static Predicate searchDuplicate(ReportTemplateDetailDto search) {
        BooleanBuilder bb = new BooleanBuilder();
        if (StringUtils.isNotEmpty(search.getId())) {
            bb.and(reportTemplate.id.ne(search.getId()));
        }
        if (StringUtils.isNotEmpty(search.getTestAttributeId())) {
            bb.and(reportTemplate.testItemAttributeId.eq(search.getTestAttributeId()));
        }
        if (StringUtils.isNotEmpty(search.getReportTemplateName())) {
            bb.and(reportTemplate.reportTemplateName.equalsIgnoreCase(search.getReportTemplateName()));
        }
        return bb;
    }
}
