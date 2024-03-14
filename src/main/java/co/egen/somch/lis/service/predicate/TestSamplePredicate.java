package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.TestSampleSearchDto;
import co.egen.somch.lis.entity.QTestSample;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class TestSamplePredicate {

    private final static QTestSample qItemSample = QTestSample.testSample;

    public static Predicate searchTestSampleSetup(TestSampleSearchDto testSampleSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (null != testSampleSearchDto.getSampleName() && StringUtils.isNotBlank(testSampleSearchDto.getSampleName())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qItemSample.sampleName.containsIgnoreCase(testSampleSearchDto.getSampleName()));
            b.and(storeBB);
        }
        if (Objects.nonNull(testSampleSearchDto.getEnabled())) {
            b.and(qItemSample.enabled.eq(testSampleSearchDto.getEnabled()));
        }

        return b;
    }
}
