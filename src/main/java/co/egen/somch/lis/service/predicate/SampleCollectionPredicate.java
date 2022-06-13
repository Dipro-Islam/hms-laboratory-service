package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.entity.QSampleCollection;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class SampleCollectionPredicate {
    private final static QSampleCollection Q_SAMPLE_COLLECTION = QSampleCollection.sampleCollection;

    public SampleCollectionPredicate() {
        super();
    }

    public static Predicate searchSampleCollection(SampleCollectionDto sampleCollectionDto) {
        BooleanBuilder b = new BooleanBuilder();

        if(StringUtils.isNotBlank(sampleCollectionDto.getSearchTerm())) {
            b.or(Q_SAMPLE_COLLECTION.barcodeUid.containsIgnoreCase(sampleCollectionDto.getSearchTerm()));
        }
        return b;
    }
}
