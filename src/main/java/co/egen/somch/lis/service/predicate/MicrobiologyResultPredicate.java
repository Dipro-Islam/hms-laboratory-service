package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.entity.QMicrobiologyResult;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class MicrobiologyResultPredicate {

    private final static QMicrobiologyResult Q_MICROBIOLOGY_RESULT = QMicrobiologyResult.microbiologyResult;

    public MicrobiologyResultPredicate() {
        super();
    }

    public static Predicate findByPatientTestDetailId(String id) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (StringUtils.isNotBlank(id)) {
            booleanBuilder.and(Q_MICROBIOLOGY_RESULT.patientTestDetail.id.eq(id));
        }
        return booleanBuilder;
    }

}
