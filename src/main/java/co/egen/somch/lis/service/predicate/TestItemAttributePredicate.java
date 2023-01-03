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
            //todo use containsIgnoreCase instead like
            booleanBuilder.or(qTestItemAttribute.testItem.name.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.attributeSerialNo.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.attributeName.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.attributeGroupSerialNo.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.testItemAttributeGroup.attributeGroupName.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.attributeGroupId.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.defaultValue.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.resultUnit.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.normalRange.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.showInd.like("%" + globalTextSearchDto.getGlobalText() + "%"))
                    .or(qTestItemAttribute.hidePermanent.like("%" + globalTextSearchDto.getGlobalText() + "%"));
            b.and(booleanBuilder);
        }
        return b;
    }
}
