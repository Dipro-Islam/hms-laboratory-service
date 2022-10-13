package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.TestReferenceValueDto;
import co.egen.somch.lis.entity.QTestReferenceValue;
import com.querydsl.core.BooleanBuilder;
import org.apache.commons.lang3.StringUtils;
import com.querydsl.core.types.Predicate;

public class TestReferenceValuePredicate {

    private final static QTestReferenceValue Q_TEST_REFERENCE_VALUE = QTestReferenceValue.testReferenceValue;

    public TestReferenceValuePredicate() {
        super();
    }

    public static Predicate searchTestReferenceValue(TestReferenceValueDto testReferenceValueDto) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();

        if(StringUtils.isNotBlank(testReferenceValueDto.getSearchTerm())) {
            BooleanBuilder b = new BooleanBuilder();
            b.or(Q_TEST_REFERENCE_VALUE.analyzerdtlNo.like("%" + testReferenceValueDto.getSearchTerm() + "%"))
                    .or(Q_TEST_REFERENCE_VALUE.testItemAttribute.attributeName.containsIgnoreCase(testReferenceValueDto.getSearchTerm()));
            booleanBuilder.and(b);
        }

        return booleanBuilder;
    }
}
