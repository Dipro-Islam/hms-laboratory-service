package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.MicrobiologyMiscSetupDto;
import co.egen.somch.lis.entity.QMicrobiologyMiscSetup;
import co.egen.somch.lis.enums.MBMiscIndicator;
import co.egen.somch.lis.enums.MBMiscKey;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class MicrobiologyMiscSetupPredicate {
    private final static QMicrobiologyMiscSetup Q_MICROBIOLOGY_MISC_SETUP = QMicrobiologyMiscSetup.microbiologyMiscSetup;

    public MicrobiologyMiscSetupPredicate() {
        super();
    }

    public static Predicate findByKey(MBMiscKey key) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (null != key) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.eq(key));
        }
        return booleanBuilder;
    }

    public static Predicate findByIndicator(MBMiscIndicator indicator) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (null != indicator) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.indicator.eq(indicator));
        }
        return booleanBuilder;
    }

    public static Predicate findByKeyAndIndicator(MBMiscKey key, MBMiscIndicator indicator) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (null != indicator) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.indicator.eq(indicator));
        }
        if (null != key) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.eq(key));
        }
        return booleanBuilder;
    }

    public static Predicate searchMicrobiologyMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (null != microbiologyMiscSetupDto.getKey()) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.eq(microbiologyMiscSetupDto.getKey()));
        }
        if (StringUtils.isNotBlank(microbiologyMiscSetupDto.getValue())) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.value.eq(microbiologyMiscSetupDto.getValue()));
        }
        if (null != microbiologyMiscSetupDto.getIndicator()) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.indicator.eq(microbiologyMiscSetupDto.getIndicator()));
        }
        return booleanBuilder;
    }

}
