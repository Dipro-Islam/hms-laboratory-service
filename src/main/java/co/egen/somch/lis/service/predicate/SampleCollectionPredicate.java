package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.entity.QSampleCollection;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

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

    public static Predicate getSampleCollection(List<String> ids) {
        BooleanBuilder b = new BooleanBuilder();

        if (ids.size() > 0) {
            b.and(Q_SAMPLE_COLLECTION.id.in(ids));
        }
        return b;
    }

    public static Predicate searchSampleCollectionByDepartmentIdAndSampleIdAndSampleContainerId(String departmentId, String sampleId, String sampleContainerId) {
        BooleanBuilder b = new BooleanBuilder();
        if (StringUtils.isNotBlank(departmentId)
                && StringUtils.isNotBlank(sampleId)
                && StringUtils.isNotBlank(sampleContainerId)) {

            b.and(Q_SAMPLE_COLLECTION.departmentId.containsIgnoreCase(departmentId))
                    .and(Q_SAMPLE_COLLECTION.sampleId.containsIgnoreCase(sampleId))
                    .and(Q_SAMPLE_COLLECTION.sampleContainerId.containsIgnoreCase(sampleContainerId));
        }
        return b;
    }
}
