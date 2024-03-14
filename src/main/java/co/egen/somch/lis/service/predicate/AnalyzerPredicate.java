package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.entity.QAnalyzer;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class AnalyzerPredicate {

  private final static QAnalyzer qAnalyzer = QAnalyzer.analyzer;

  public AnalyzerPredicate() {
    super();
  }

  public static Predicate duplicateAnalyzerCheck(AnalyzerDto analyzerDto) {
    BooleanBuilder bb = new BooleanBuilder();
    bb.and(qAnalyzer.analyzerUid.equalsIgnoreCase(analyzerDto.getAnalyzerUid()));

    if (StringUtils.isNotBlank(analyzerDto.getId())) {
      bb.and(qAnalyzer.id.ne(analyzerDto.getId()));
    }
    return bb;
  }

  public static Predicate searchAnalyzer(AnalyzerDto analyzerDto) {
    BooleanBuilder b = new BooleanBuilder();
    if (StringUtils.isNotBlank(analyzerDto.getSearchTerm())) {
      b.or(qAnalyzer.analyzerUid.containsIgnoreCase(analyzerDto.getSearchTerm()))
          .or(qAnalyzer.analyzerName.containsIgnoreCase(analyzerDto.getSearchTerm()));
    }
    return b;
  }

}
