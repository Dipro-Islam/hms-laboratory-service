package co.egen.somch.lis.service.predicate;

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

    public static Predicate searchAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        BooleanBuilder b = new BooleanBuilder();

        if(StringUtils.isNotBlank(analyzerAttributeAligningDto.getSearchTerm())) {
            b.or(Q_ANALYZER_ATTRIBUTE_ALIGNING.analyzerAttribute.analyzerAttributeName.containsIgnoreCase(analyzerAttributeAligningDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE_ALIGNING.testItemAttribute.testItem.itemName.containsIgnoreCase(analyzerAttributeAligningDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE_ALIGNING.testItemAttribute.attributeName.containsIgnoreCase(analyzerAttributeAligningDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE_ALIGNING.analyzerAttribute.analyzer.analyzerName.containsIgnoreCase(analyzerAttributeAligningDto.getSearchTerm()))
                    .or(Q_ANALYZER_ATTRIBUTE_ALIGNING.analyzerAttribute.analyzerAttributeCode.containsIgnoreCase(analyzerAttributeAligningDto.getSearchTerm()))

            ;
        }
        return b;
    }
}
