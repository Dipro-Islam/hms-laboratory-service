package co.egen.somch.lis.service.sampleCollection;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.entity.QSampleCollection;
import co.egen.somch.lis.entity.QTestSample;
import co.egen.somch.lis.entity.QTestSampleContainer;
import co.egen.somch.lis.entity.SampleCollection;
import co.egen.somch.lis.repository.SampleCollectionRepository;
import co.egen.somch.lis.service.predicate.SampleCollectionPredicate;
import co.egen.somch.lis.service.transform.SampleCollectionTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@AllArgsConstructor
@Slf4j
@Service
public class SampleCollectionServiceImpl implements SampleCollectionService{
    private final SampleCollectionRepository sampleCollectionRepository;
    private final EntityManager entityManager;

    @Override
    public SampleCollectionDto save(SampleCollectionDto sampleCollectionDto) {
        return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(),
                sampleCollectionRepository.save(SampleCollectionTransformService.toSampleCollection(new SampleCollection(), sampleCollectionDto)));
    }

    @Override
    public SampleCollectionDto update(SampleCollectionDto sampleCollectionDto) {
        Optional<SampleCollection> sampleCollectionOptional = sampleCollectionRepository.findById(sampleCollectionDto.getId());
        if(sampleCollectionOptional.isEmpty()) {
            throw new NotFoundException(String.format("Sample Collection is not found with id [%s]", sampleCollectionDto.getId()));
        }
        AtomicReference<SampleCollection> sampleCollectionAtomicReference = new AtomicReference<>();
        sampleCollectionOptional.ifPresent(analyzer-> {
            sampleCollectionAtomicReference.set(sampleCollectionRepository.save(SampleCollectionTransformService.toSampleCollection(sampleCollectionOptional.get(), sampleCollectionDto)));
        });
        return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(), sampleCollectionAtomicReference.get());
    }

    @Override
    public void delete(String id) {
        sampleCollectionRepository.deleteById(id);
    }

    @Override
    public SampleCollectionDto getById(String id) {
        if(StringUtils.isBlank(id)) {
            throw new IllegalArgumentException(String.format("sample collection Id cannot be empty [%s]",id));
        }
        Optional<SampleCollection> sampleCollectionOptional = sampleCollectionRepository.findById(id);
        if(sampleCollectionOptional.isEmpty()) {
            throw new NotFoundException(String.format("sample collection is not found with id [%s]", id));
        }
        return SampleCollectionTransformService.toSampleCollectionDto(new SampleCollectionDto(), sampleCollectionOptional.get());
    }

    @Override
    public Page<SampleCollectionDto> searchSampleCollectionPage(SampleCollectionDto sampleCollectionDto) {
        if(sampleCollectionDto==null) {
            throw new NotFoundException("sampleCollectionDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(sampleCollectionDto.getOffset(), sampleCollectionDto.getSize(), Sort.by("id").descending());
        Predicate predicate = SampleCollectionPredicate.searchSampleCollection(sampleCollectionDto);

        final QTestSample qTestSample = QTestSample.testSample;
        final QTestSampleContainer qTestSampleContainer = QTestSampleContainer.testSampleContainer;
        final QSampleCollection qSampleCollection = QSampleCollection.sampleCollection;
        final JPAQuery<SampleCollection> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(SampleCollection.class));
        query.from(qSampleCollection)
                .leftJoin(qSampleCollection.testSample, qTestSample)
                .leftJoin(qTestSampleContainer)
                .where(predicate)
                .orderBy(qSampleCollection.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return null;
    }
}
