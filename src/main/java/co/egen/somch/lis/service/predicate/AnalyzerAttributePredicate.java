package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import co.egen.somch.lis.entity.QAnalyzerAttribute;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class AnalyzerAttributePredicate {
    private final static QAnalyzerAttribute Q_ANALYZER_ATTRIBUTE = QAnalyzerAttribute.analyzerAttribute;

    public AnalyzerAttributePredicate() {
        super();
    }

    public static Predicate searchAnalyzerAttribute(AnalyzerAttributeDto analyzerAttributeDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (StringUtils.isNotBlank(analyzerAttributeDto.getSearchTerm())) {
            b.or(Q_ANALYZER_ATTRIBUTE.analyzerAttributeCode.containsIgnoreCase(analyzerAttributeDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE.analyzerAttributeName.containsIgnoreCase(analyzerAttributeDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE.resultUnit.containsIgnoreCase(analyzerAttributeDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE.normalRange.containsIgnoreCase(analyzerAttributeDto.getSearchTerm()));

        }
        return b;
    }

    public static Predicate searchAnalyzerAttributeByAnalyzerId(String id) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(Q_ANALYZER_ATTRIBUTE.analyzer.id.eq(id));
        return booleanBuilder;
    }
}
