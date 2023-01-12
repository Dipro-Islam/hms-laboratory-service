package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.controller.requestDto.AnalyzerAttributeAligningSearchDto;
import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import co.egen.somch.lis.entity.QAnalyzerAttributeAligning;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class AnalyzerAttributeAligningPredicate {
    private final static QAnalyzerAttributeAligning Q_ANALYZER_ATTRIBUTE_ALIGNING = QAnalyzerAttributeAligning.analyzerAttributeAligning;

    public AnalyzerAttributeAligningPredicate(){
        super();
    }

    public static Predicate searchAnalyzerAttributeAligning(AnalyzerAttributeAligningSearchDto analyzerAttributeAligningSearchDto) {
        BooleanBuilder b = new BooleanBuilder();

        if(StringUtils.isNotBlank(analyzerAttributeAligningSearchDto.getSearchTerm())) {
            b.or(Q_ANALYZER_ATTRIBUTE_ALIGNING.analyzerAttribute.analyzerAttributeName.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE_ALIGNING.testItemAttribute.testItem.name.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE_ALIGNING.testItemAttribute.attributeName.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE_ALIGNING.analyzerAttribute.analyzer.analyzerName.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE_ALIGNING.analyzerAttribute.analyzerAttributeCode.containsIgnoreCase(analyzerAttributeAligningSearchDto.getSearchTerm()))

            ;
        }
        return b;
    }
}
