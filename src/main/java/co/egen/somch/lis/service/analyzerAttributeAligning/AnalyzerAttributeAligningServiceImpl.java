package co.egen.somch.lis.service.analyzerAttributeAligning;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import co.egen.somch.lis.entity.AnalyzerAttributeAligning;
import co.egen.somch.lis.entity.QAnalyzerAttribute;
import co.egen.somch.lis.entity.QAnalyzerAttributeAligning;
import co.egen.somch.lis.entity.QTestItemAttribute;
import co.egen.somch.lis.projection.AnalyzerAttributeAligningProjection;
import co.egen.somch.lis.projection.QAnalyzerAttributeAligningProjection;
import co.egen.somch.lis.repository.AnalyzerAttributeAligningRepository;
import co.egen.somch.lis.service.predicate.AnalyzerAttributeAligningPredicate;
import co.egen.somch.lis.service.transform.AnalyzerAttributeAligningTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@RequiredArgsConstructor
@Service
public class AnalyzerAttributeAligningServiceImpl implements AnalyzerAttributeAligningService {

    private final AnalyzerAttributeAligningRepository analyzerAttributeAligningRepository;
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
        if (analyzerAttributeAligningOptional.isEmpty()) {
            throw new NotFoundException(String.format("Analyzer Attribute Aligning is not found with id [%s]", analyzerAttributeAligningDto.getId()));
        }
        AtomicReference<AnalyzerAttributeAligning> analyzerAttributeAligningAtomicReference = new AtomicReference<>();
        analyzerAttributeAligningOptional.ifPresent(analyzer -> {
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
        if (StringUtils.isBlank(id)) {
            throw new IllegalArgumentException(String.format("analyzerAttributeAligningId cannot be empty [%s]", id));
        }
        Optional<AnalyzerAttributeAligning> analyzerAttributeAligningOptional = analyzerAttributeAligningRepository.findById(id);
        if (analyzerAttributeAligningOptional.isEmpty()) {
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

        final QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;
        final QAnalyzerAttribute qAnalyzerAttribute = QAnalyzerAttribute.analyzerAttribute;
        final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;


        final JPAQuery<AnalyzerAttributeAligning> query = new JPAQuery<>(entityManager);
        query.from(qAnalyzerAttributeAligning)
                .leftJoin(qAnalyzerAttribute).on(qAnalyzerAttributeAligning.analyzerAttributeId.eq(qAnalyzerAttribute.id))
                .leftJoin(qTestItemAttribute).on(qAnalyzerAttributeAligning.testItemAttributeId.eq(qTestItemAttribute.id))
                .where(analyzerAttributeAligningPredicate)
                .orderBy(qAnalyzerAttributeAligning.createdDate.desc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        List<AnalyzerAttributeAligningProjection> analyzerAttributeAligningProjectionList = query.select(new QAnalyzerAttributeAligningProjection(
                qAnalyzerAttributeAligning.id,
                qAnalyzerAttribute.analyzer.analyzerName,
                qAnalyzerAttribute.analyzer.id,
                qAnalyzerAttributeAligning.analyzerAttributeId,
                qAnalyzerAttribute.analyzerAttributeCode,
                qAnalyzerAttribute.analyzerAttributeName,
                qTestItemAttribute.testItemId,
                qTestItemAttribute.testItem.testItemCode,
                qTestItemAttribute.testItem.itemName,
                qTestItemAttribute.id,
                qTestItemAttribute.attributeName
        )).fetch();

        return new PageImpl<>(analyzerAttributeAligningProjectionList, pageable, query.fetchCount());
    }
}
