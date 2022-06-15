package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.entity.QTestItemAttributeGroup;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class TestAttributeGroupPredicateService {
    private final static QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;

    public static Predicate searchTestItemAttributeGroup(GlobalTextSearchDto globalTextSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (null != globalTextSearchDto.getGlobalText() && StringUtils.isNotBlank(globalTextSearchDto.getGlobalText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qTestItemAttributeGroup.attributeGroupName.like("%" + globalTextSearchDto.getGlobalText() + "%"));
            b.and(storeBB);
        }
        return b;
    }
}
