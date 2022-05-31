package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.TestSampleContainerSearchDto;
import co.egen.somch.lis.entity.QTestSampleContainer;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class TestSampleContainerPredicateService {
    private final static QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;

    public static Predicate searchTestSampleContainerSetup(TestSampleContainerSearchDto testSampleContainerSearchDto) {
        BooleanBuilder b = new BooleanBuilder();
        if (null != testSampleContainerSearchDto.getSampleContainerName() && StringUtils.isNotBlank(testSampleContainerSearchDto.getSampleContainerName())) {
            BooleanBuilder storeBB = new BooleanBuilder();
            storeBB.and(qTestSampleContainer.sampleContainerName.like("%" + testSampleContainerSearchDto.getSampleContainerName() + "%"));
            b.and(storeBB);
        }
        return b;
    }
}
