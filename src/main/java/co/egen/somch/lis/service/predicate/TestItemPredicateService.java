package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.TestItemSearchDto;
import co.egen.somch.lis.entity.QTestItem;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Objects;

public class TestItemPredicateService {
    private final static QTestItem Q_TEST_ITEM = QTestItem.testItem;

    public static Predicate searchTestItemSetup(TestItemSearchDto testItemSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (null != testItemSearchDto.getGlobalText() && StringUtils.isNotBlank(testItemSearchDto.getGlobalText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.or(Q_TEST_ITEM.testItemRate.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.departmentId.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.testItemCode.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.testSample.sampleName.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.testSampleContainer.sampleContainerName.like("%" + testItemSearchDto.getGlobalText() + "%"))
                    .or(Q_TEST_ITEM.testTemplate.templateName.like("%" + testItemSearchDto.getGlobalText() + "%"))
            ;
            b.and(storeBB);
        }
        return b;
    }

    public static Predicate searchTestItemByIds(List<String> ids) {
        BooleanBuilder b = new BooleanBuilder();
        if (Objects.nonNull(ids)) {
            b.and(Q_TEST_ITEM.id.in(ids));
        }
        return b;
    }
}
