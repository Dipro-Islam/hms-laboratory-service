package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.entity.QTestItemAttribute;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class TestItemAttributePredicate {
    private final static QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;

    public static Predicate searchItemAttribute(GlobalTextSearchDto globalTextSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (null != globalTextSearchDto.getGlobalText() && StringUtils.isNotBlank(globalTextSearchDto.getGlobalText())) {
            BooleanBuilder booleanBuilder = new BooleanBuilder();
            booleanBuilder.or(qTestItemAttribute.testItem.name.containsIgnoreCase(globalTextSearchDto.getGlobalText()))
                    .or(qTestItemAttribute.attributeSerialNo.eq(Integer.parseInt(globalTextSearchDto.getGlobalText())))
                    .or(qTestItemAttribute.attributeName.containsIgnoreCase(globalTextSearchDto.getGlobalText()))
                    .or(qTestItemAttribute.attributeGroupSerialNo.eq(Integer.parseInt(globalTextSearchDto.getGlobalText())))
                    .or(qTestItemAttribute.testItemAttributeGroup.attributeGroupName.like(globalTextSearchDto.getGlobalText()))
                    .or(qTestItemAttribute.attributeGroupId.containsIgnoreCase(globalTextSearchDto.getGlobalText()))
                    .or(qTestItemAttribute.defaultValue.containsIgnoreCase(globalTextSearchDto.getGlobalText()))
                    .or(qTestItemAttribute.resultUnit.containsIgnoreCase(globalTextSearchDto.getGlobalText()))
                    .or(qTestItemAttribute.normalRange.containsIgnoreCase(globalTextSearchDto.getGlobalText()))
                    .or(qTestItemAttribute.showInd.eq(Integer.parseInt(globalTextSearchDto.getGlobalText())));
            b.and(booleanBuilder);
        }
        return b;
    }
}
