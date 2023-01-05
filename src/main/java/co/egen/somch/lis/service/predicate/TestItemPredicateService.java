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
        if (null != testItemSearchDto.getGlobalSearchText() && StringUtils.isNotBlank(testItemSearchDto.getGlobalSearchText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.or(Q_TEST_ITEM.rate.eq(Double.parseDouble(testItemSearchDto.getGlobalSearchText())))
                    .or(Q_TEST_ITEM.departmentId.eq(testItemSearchDto.getGlobalSearchText()))
                    .or(Q_TEST_ITEM.code.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()))
                    .or(Q_TEST_ITEM.testSample.sampleName.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()))
                    .or(Q_TEST_ITEM.testSampleContainer.sampleContainerName.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()))
                    .or(Q_TEST_ITEM.testTemplate.templateName.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()))
            ;
            b.and(storeBB);
        }
        return b;
    }

    public static Predicate searchEnabledTestItem(TestItemSearchDto testItemSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (null != testItemSearchDto.getGlobalSearchText() && StringUtils.isNotBlank(testItemSearchDto.getGlobalSearchText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.or(Q_TEST_ITEM.rate.eq(Double.parseDouble(testItemSearchDto.getGlobalSearchText())))
                    .or(Q_TEST_ITEM.departmentId.eq(testItemSearchDto.getGlobalSearchText()))
                    .or(Q_TEST_ITEM.code.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()))
                    .or(Q_TEST_ITEM.testSample.sampleName.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()))
                    .or(Q_TEST_ITEM.testSampleContainer.sampleContainerName.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()))
                    .or(Q_TEST_ITEM.testTemplate.templateName.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()))
            ;
            b.and(storeBB);
        }

        if (StringUtils.isNotBlank(testItemSearchDto.getTestItemName())) {
            b.and(Q_TEST_ITEM.name.containsIgnoreCase(testItemSearchDto.getTestItemName()));
        }
        if (StringUtils.isNotBlank(testItemSearchDto.getSampleId())) {
            b.and(Q_TEST_ITEM.sampleId.eq(testItemSearchDto.getSampleId()));
        }

        if (StringUtils.isNotBlank(testItemSearchDto.getDepartmentId())) {
            b.and(Q_TEST_ITEM.departmentId.eq(testItemSearchDto.getDepartmentId()));
        }
        if (StringUtils.isNotBlank(testItemSearchDto.getTemplateId())) {
            b.and(Q_TEST_ITEM.testTemplateId.eq(testItemSearchDto.getTemplateId()));
        }
        if (StringUtils.isNotBlank(testItemSearchDto.getCode())) {
            b.and(Q_TEST_ITEM.code.containsIgnoreCase(testItemSearchDto.getCode()));
        }
        if (null != testItemSearchDto.getEnabled() && testItemSearchDto.getEnabled().equals(true)) {
            b.and(Q_TEST_ITEM.enabled.eq(true));
        } else if (null != testItemSearchDto.getEnabled() && testItemSearchDto.getEnabled().equals(false)) {
            b.and(Q_TEST_ITEM.enabled.eq(false));
        }
        return b;
    }

    public static Predicate searchTestItemSetupByName(TestItemSearchDto testItemSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (null != testItemSearchDto.getGlobalSearchText() && StringUtils.isNotBlank(testItemSearchDto.getGlobalSearchText())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.or(Q_TEST_ITEM.name.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()));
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
