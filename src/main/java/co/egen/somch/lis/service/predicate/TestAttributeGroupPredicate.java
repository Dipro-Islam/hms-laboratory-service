package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.entity.QTestItemAttributeGroup;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class TestAttributeGroupPredicate {
    private final static QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;

    public static Predicate searchTestItemAttributeGroup(GlobalTextSearchDto globalTextSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        //todo use containsIgnoreCase instead like
        if (null != globalTextSearchDto.getGlobalText() && StringUtils.isNotBlank(globalTextSearchDto.getGlobalText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qTestItemAttributeGroup.attributeGroupName.like("%" + globalTextSearchDto.getGlobalText() + "%"));
            b.and(storeBB);
        }
        if (null != globalTextSearchDto.getGlobalSearchText() && StringUtils.isNotBlank(globalTextSearchDto.getGlobalSearchText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qTestItemAttributeGroup.attributeGroupName.containsIgnoreCase(globalTextSearchDto.getGlobalSearchText()));
            b.and(storeBB);
        }
        return b;
    }
}
