package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.TestSampleSearchDto;
import co.egen.somch.lis.entity.QTestSample;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class TestSamplePredicateService {
    private final static QTestSample qItemSample = QTestSample.testSample;

    public static Predicate searchTestSampleSetup(TestSampleSearchDto testSampleSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (null != testSampleSearchDto.getSampleName() && StringUtils.isNotBlank(testSampleSearchDto.getSampleName())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qItemSample.sampleName.like("%" + testSampleSearchDto.getSampleName() + "%"));
            b.and(storeBB);
        }
        return b;
    }
}
