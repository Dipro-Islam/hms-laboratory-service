package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.MicrobiologyMiscSetupDto;
import co.egen.somch.lis.entity.QMicrobiologyMiscSetup;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class MicrobiologyMiscSetupPredicate {
    private final static QMicrobiologyMiscSetup Q_MICROBIOLOGY_MISC_SETUP = QMicrobiologyMiscSetup.microbiologyMiscSetup;

    public MicrobiologyMiscSetupPredicate() {
        super();
    }

    public static Predicate findByKey(String key) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (StringUtils.isNotBlank(key)) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.equalsIgnoreCase(key));
        }
        return booleanBuilder;
    }

    public static Predicate findByIndicator(String indicator) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (StringUtils.isNotBlank(indicator)) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.indicator.equalsIgnoreCase(indicator));
        }
        return booleanBuilder;
    }

    public static Predicate findByKeyAndIndicator(String key, String indicator) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (StringUtils.isNotBlank(indicator)) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.indicator.equalsIgnoreCase(indicator));
        }
        if (StringUtils.isNotBlank(key)) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.equalsIgnoreCase(key));
        }
        return booleanBuilder;
    }

    public static Predicate searchMicrobiologyMiscSetup(MicrobiologyMiscSetupDto microbiologyMiscSetupDto) {
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (StringUtils.isNotBlank(microbiologyMiscSetupDto.getKey())) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.equalsIgnoreCase(microbiologyMiscSetupDto.getKey()));
        }
        if (StringUtils.isNotBlank(microbiologyMiscSetupDto.getValue())) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.equalsIgnoreCase(microbiologyMiscSetupDto.getValue()));
        }
        if (StringUtils.isNotBlank(microbiologyMiscSetupDto.getIndicator())) {
            booleanBuilder.and(Q_MICROBIOLOGY_MISC_SETUP.key.equalsIgnoreCase(microbiologyMiscSetupDto.getIndicator()));
        }
        return booleanBuilder;
    }

}
