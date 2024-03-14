package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.controller.requestDto.AnalyzerAttributeSearchDto;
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

  public static Predicate searchAnalyzerAttribute(AnalyzerAttributeSearchDto analyzerAttributeSearchDto) {
    BooleanBuilder b = new BooleanBuilder();
    if (StringUtils.isNotBlank(analyzerAttributeSearchDto.getSearchTerm())) {
      b.or(Q_ANALYZER_ATTRIBUTE.analyzerAttributeUid.containsIgnoreCase(analyzerAttributeSearchDto.getSearchTerm()))
          .or(Q_ANALYZER_ATTRIBUTE.analyzerAttributeName.containsIgnoreCase(analyzerAttributeSearchDto.getSearchTerm()))
          .or(Q_ANALYZER_ATTRIBUTE.analyzerName.containsIgnoreCase(analyzerAttributeSearchDto.getSearchTerm()))
          .or(Q_ANALYZER_ATTRIBUTE.analyzerUid.containsIgnoreCase(analyzerAttributeSearchDto.getSearchTerm()))
          .or(Q_ANALYZER_ATTRIBUTE.resultUnit.containsIgnoreCase(analyzerAttributeSearchDto.getSearchTerm()))
          .or(Q_ANALYZER_ATTRIBUTE.normalRange.containsIgnoreCase(analyzerAttributeSearchDto.getSearchTerm()));

    }
    return b;
  }

  public static Predicate searchAnalyzerAttributeByAnalyzerId(String id) {
    BooleanBuilder booleanBuilder = new BooleanBuilder();
    booleanBuilder.and(Q_ANALYZER_ATTRIBUTE.analyzer.id.eq(id));
    return booleanBuilder;
  }

  public static Predicate duplicateAnalyzerWithAnalyzerAttributeCheck(AnalyzerAttributeDto analyzerAttributeDto) {
    BooleanBuilder booleanBuilder = new BooleanBuilder();
    booleanBuilder.and(Q_ANALYZER_ATTRIBUTE.analyzerId.eq(analyzerAttributeDto.getAnalyzerDto().getId()));
    booleanBuilder.and(Q_ANALYZER_ATTRIBUTE.analyzerAttributeUid.equalsIgnoreCase(analyzerAttributeDto.getAnalyzerAttributeUid()));
    booleanBuilder.and(Q_ANALYZER_ATTRIBUTE.analyzerAttributeName.equalsIgnoreCase(analyzerAttributeDto.getAnalyzerAttributeName()));
    if (StringUtils.isNotBlank(analyzerAttributeDto.getId())) {
      booleanBuilder.and(Q_ANALYZER_ATTRIBUTE.id.ne(analyzerAttributeDto.getId()));
    }
    return booleanBuilder;
  }
}
