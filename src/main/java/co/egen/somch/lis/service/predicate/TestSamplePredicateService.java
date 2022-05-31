package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.TestSampleSearchDto;
import co.egen.somch.lis.entity.QTestSampleSetup;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class TestSamplePredicateService {
    private final static QTestSampleSetup qItemSampleSetup = QTestSampleSetup.testSampleSetup;

    public static Predicate searchTestSampleSetup(TestSampleSearchDto testSampleSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (testSampleSearchDto.getSampleName() != null && StringUtils.isNotBlank(testSampleSearchDto.getSampleName())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qItemSampleSetup.sampleName.like("%" + testSampleSearchDto.getSampleName() + "%"));
            b.and(storeBB);
        }
        return b;
    }
}
