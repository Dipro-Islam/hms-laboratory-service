package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.TestItemSearchDto;
import co.egen.somch.lis.entity.QTestItem;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class TestItemPredicateService {
    private final static QTestItem Q_TEST_ITEM = QTestItem.testItem;

    public static Predicate searchTestItemSetup(TestItemSearchDto testItemSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (testItemSearchDto.getGlobalText() != null && StringUtils.isNotBlank(testItemSearchDto.getGlobalText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.or(Q_TEST_ITEM.testItemRate.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.serviceUnitId.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.testItemUid.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.testSampleSetup.sampleName.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.testSampleContainer.sampleContainerName.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.testTemplate.templateName.like("%" + testItemSearchDto.getGlobalText() + "%"))
            ;
            b.and(storeBB);
        }
        return b;
    }
}
