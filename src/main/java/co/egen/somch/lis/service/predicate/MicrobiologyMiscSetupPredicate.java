package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.MicrobiologyMiscSetupDto;
import co.egen.somch.lis.entity.MicrobiologyMiscSetup;
import co.egen.somch.lis.entity.QMicrobiologyMiscSetup;
import co.egen.somch.lis.enums.MBMiscIndicator;
import co.egen.somch.lis.enums.MBMiscKey;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class MicrobiologyMiscSetupPredicate {

    private final static QMicrobiologyMiscSetup Q_MICROBIOLOGY_MISC_SETUP = QMicrobiologyMiscSetup.microbiologyMiscSetup;

    public MicrobiologyMiscSetupPredicate() {
        super();
    }

    public static Predicate findByKey(MBMiscKey key) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (Objects.nonNull(key)) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.eq(key));
        }
        return booleanBuilder;
    }

    public static Predicate findByIndicator(MBMiscIndicator indicator) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (Objects.nonNull(indicator)) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.indicator.eq(indicator));
        }
        return booleanBuilder;
    }

    public static Predicate findByKeyAndIndicator(MBMiscKey key, MBMiscIndicator indicator) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (Objects.nonNull(indicator)) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.indicator.eq(indicator));
        }
        if (Objects.nonNull(key)) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.eq(key));
        }
        return booleanBuilder;
    }

    public static Predicate searchMicrobiologyMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (StringUtils.isNotBlank(microbiologyMiscSetupDto.getSearchTerm())) {
            booleanBuilder.or(Q_MICROBIOLOGY_MISC_SETUP.value.containsIgnoreCase(microbiologyMiscSetupDto.getSearchTerm()))
                    .or(Q_MICROBIOLOGY_MISC_SETUP.key.stringValue().containsIgnoreCase(microbiologyMiscSetupDto.getSearchTerm()))
                    .or(Q_MICROBIOLOGY_MISC_SETUP.indicator.stringValue().containsIgnoreCase(microbiologyMiscSetupDto.getSearchTerm()));
        }
        if (Objects.nonNull(microbiologyMiscSetupDto.getKey())) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.eq(microbiologyMiscSetupDto.getKey()));
        }
        if (Objects.nonNull(microbiologyMiscSetupDto.getIndicator())) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.indicator.eq(microbiologyMiscSetupDto.getIndicator()));
        }
        return booleanBuilder;
    }

}
