package co.egen.somch.lis.service.analyzerAttributeAligning;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import co.egen.somch.lis.dto.projection.AnalyzerAttributeAligningProjection;
import co.egen.somch.lis.dto.projection.QAnalyzerAttributeAligningProjection;
import co.egen.somch.lis.entity.AnalyzerAttributeAligning;
import co.egen.somch.lis.entity.QAnalyzer;
import co.egen.somch.lis.entity.QAnalyzerAttribute;
import co.egen.somch.lis.entity.QAnalyzerAttributeAligning;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.repository.AnalyzerAttributeAligningRepository;
import co.egen.somch.lis.service.analyzerAttribute.AnalyzerAttributeService;
import co.egen.somch.lis.service.predicate.AnalyzerAttributeAligningPredicate;
import co.egen.somch.lis.service.testItem.TestItemSetupService;
import co.egen.somch.lis.service.transform.AnalyzerAttributeAligningTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@RequiredArgsConstructor
@Service
public class AnalyzerAttributeAligningServiceImpl implements AnalyzerAttributeAligningService {

    private final AnalyzerAttributeAligningRepository analyzerAttributeAligningRepository;
    private final TestItemSetupService testItemSetupService;
    private final AnalyzerAttributeService analyzerAttributeService;
    private final EntityManager entityManager;

    @Override
    public AnalyzerAttributeAligningDto saveAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        AnalyzerAttributeAligning analyzerAttributeAligning = analyzerAttributeAligningRepository.save(AnalyzerAttributeAligningTransformService
                .toAnalyzerAttributeAligning(new AnalyzerAttributeAligning(), analyzerAttributeAligningDto));
        return AnalyzerAttributeAligningTransformService
                .toAnalyzerAttributeAligningDto(new AnalyzerAttributeAligningDto(), analyzerAttributeAligning);
    }

    @Override
    public AnalyzerAttributeAligningDto updateAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        Optional<AnalyzerAttributeAligning> analyzerAttributeAligningOptional = analyzerAttributeAligningRepository.findById(analyzerAttributeAligningDto.getId());
        if(analyzerAttributeAligningOptional.isEmpty()) {
            throw new NotFoundException(String.format("Analyzer Attribute Aligning is not found with id [%s]", analyzerAttributeAligningDto.getId()));
        }
        AtomicReference<AnalyzerAttributeAligning> analyzerAttributeAligningAtomicReference = new AtomicReference<>();
        analyzerAttributeAligningOptional.ifPresent(analyzer-> {
            analyzerAttributeAligningAtomicReference.set(analyzerAttributeAligningRepository.save(AnalyzerAttributeAligningTransformService.toAnalyzerAttributeAligning(analyzerAttributeAligningOptional.get(), analyzerAttributeAligningDto)));
        });
        return AnalyzerAttributeAligningTransformService.toAnalyzerAttributeAligningDto(new AnalyzerAttributeAligningDto(), analyzerAttributeAligningAtomicReference.get());
    }

    @Override
    public void delete(String id) {
        analyzerAttributeAligningRepository.deleteById(id);
    }

    @Override
    public AnalyzerAttributeAligningDto getByAnalyzerAttributeAligningId(String id) {
        if(StringUtils.isBlank(id)) {
            throw new IllegalArgumentException(String.format("analyzerAttributeAligningId cannot be empty [%s]",id));
        }
        Optional<AnalyzerAttributeAligning> analyzerAttributeAligningOptional = analyzerAttributeAligningRepository.findById(id);
        if(analyzerAttributeAligningOptional.isEmpty()) {
            throw new NotFoundException(String.format("Analyzer Attribute Aligning is not found with id [%s]", id));
        }
        return AnalyzerAttributeAligningTransformService.toAnalyzerAttributeAligningDto(new AnalyzerAttributeAligningDto(), analyzerAttributeAligningOptional.get());
    }

    @Override
    public Page<AnalyzerAttributeAligningProjection> searchAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        if (analyzerAttributeAligningDto == null) {
            throw new IllegalArgumentException("analyzerAttributeAligningDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(analyzerAttributeAligningDto.getOffset(), analyzerAttributeAligningDto.getSize(), Sort.by("id").descending());
        Predicate analyzerAttributeAligningPredicate = AnalyzerAttributeAligningPredicate.searchAnalyzerAttributeAligning(analyzerAttributeAligningDto);

        final QAnalyzerAttributeAligning analyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;
        final QAnalyzerAttribute analyzerAttribute = QAnalyzerAttribute.analyzerAttribute;
        final QTestItem testItem = QTestItem.testItem;
        final QAnalyzer analyzer = QAnalyzer.analyzer;
        final JPAQuery<AnalyzerAttributeAligning> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(AnalyzerAttributeAligning.class));
        query.from(analyzerAttributeAligning)
                .leftJoin(analyzerAttributeAligning.analyzerAttribute, analyzerAttribute)
                .leftJoin(analyzerAttributeAligning.testItem, testItem)
                .leftJoin(analyzerAttributeAligning.analyzerAttribute.analyzer, analyzer)
                .where(analyzerAttributeAligningPredicate)
                .orderBy(analyzerAttributeAligning.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<AnalyzerAttributeAligningProjection> analyzerAttributeAligningProjectionList =
                query.select(new QAnalyzerAttributeAligningProjection(
                        analyzerAttributeAligning.id,
                        analyzer.analyzerName,
                        analyzerAttribute.id,
                        analyzerAttribute.analyzerAttributeCode,
                        analyzerAttribute.analyzerAttributeName,
                        testItem.id,
                        testItem.testItemCode,
                        testItem.itemName
                )).fetch();

        return new PageImpl<>(analyzerAttributeAligningProjectionList, pageable, query.fetchCount());
    }
}
