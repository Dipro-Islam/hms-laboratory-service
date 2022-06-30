package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.entity.QSampleCollection;
import co.egen.somch.lis.entity.SampleCollection;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Objects;

public class SampleCollectionPredicate {
    private final static QSampleCollection Q_SAMPLE_COLLECTION = QSampleCollection.sampleCollection;

    public SampleCollectionPredicate() {
        super();
    }

    public static Predicate searchSampleCollection(SampleCollectionDto sampleCollectionDto) {
        BooleanBuilder b = new BooleanBuilder();

        if (StringUtils.isNotBlank(sampleCollectionDto.getSearchTerm())) {
            b.or(Q_SAMPLE_COLLECTION.barcodeUid.containsIgnoreCase(sampleCollectionDto.getSearchTerm()));
        }

        return b;
    }

    public static Predicate searchSampleCollections(List<String> barcodes) {
        BooleanBuilder b = new BooleanBuilder();
        if (Objects.nonNull(barcodes)) {
            b.or(Q_SAMPLE_COLLECTION.barcodeUid.in(barcodes));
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

    public static Predicate searchSampleCollectionByDepartmentIdAndSampleIdAndSampleContainerIdAndInvoiceId(SampleCollection sampleCollection) {
        BooleanBuilder b = new BooleanBuilder();
        if(StringUtils.isNotBlank(sampleCollection.getDepartmentId())
                && StringUtils.isNotBlank(sampleCollection.getSampleId())
                && StringUtils.isNotBlank(sampleCollection.getSampleContainerId())
                && StringUtils.isNotBlank(sampleCollection.getInvoiceId())) {

            b.and(Q_SAMPLE_COLLECTION.departmentId.containsIgnoreCase(sampleCollection.getDepartmentId()))
                    .and(Q_SAMPLE_COLLECTION.sampleId.containsIgnoreCase(sampleCollection.getSampleId()))
                    .and(Q_SAMPLE_COLLECTION.sampleContainerId.containsIgnoreCase(sampleCollection.getSampleContainerId()))
                    .and(Q_SAMPLE_COLLECTION.invoiceId.containsIgnoreCase(sampleCollection.getInvoiceId()));
        }
        return b;
    }
}
