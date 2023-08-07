package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.controller.requestDto.AnalyzerAttributeAligningSearchDto;
import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import co.egen.somch.lis.entity.QAnalyzerAttributeAligning;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class AnalyzerAttributeAligningPredicate {
  private final static QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;

  public AnalyzerAttributeAligningPredicate() {
    super();
  }

  public static Predicate duplicateAnalyzerAttributeAligningCheck(AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
    BooleanBuilder bb = new BooleanBuilder();

    bb.and(qAnalyzerAttributeAligning.analyzerAttributeId.eq(analyzerAttributeAligningDto.getAnalyzerAttributeDto().getId()));
    bb.and(qAnalyzerAttributeAligning.testAttributeId.eq(analyzerAttributeAligningDto.getTestItemAttributeDto().getId()));
    if (StringUtils.isNotBlank(analyzerAttributeAligningDto.getId())) {
      bb.and(qAnalyzerAttributeAligning.id.ne(analyzerAttributeAligningDto.getId()));
    }
    return bb;
  }

  public static Predicate searchAnalyzerAttributeAligning(AnalyzerAttributeAligningSearchDto analyzerAttributeAligningSearchDto) {
    BooleanBuilder b = new BooleanBuilder();

    if (StringUtils.isNotBlank(analyzerAttributeAligningSearchDto.getSearchTerm())) {
      b.or(qAnalyzerAttributeAligning.analyzerAttribute.analyzerAttributeName.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()))
          .or(qAnalyzerAttributeAligning.testItemAttribute.testItem.name.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()))
          .or(qAnalyzerAttributeAligning.testItemAttribute.attributeName.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()))
          .or(qAnalyzerAttributeAligning.analyzerAttribute.analyzer.analyzerName.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()))
          .or(qAnalyzerAttributeAligning.analyzerAttribute.analyzerAttributeUid.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()));
    }
    return b;
  }
}
