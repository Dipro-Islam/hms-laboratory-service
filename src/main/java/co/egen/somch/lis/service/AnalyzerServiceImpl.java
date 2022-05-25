package co.egen.somch.lis.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.utill.DtoToEntityConversionUtil;
import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.entity.Analyzer;
import co.egen.somch.lis.repository.AnalyzerRepository;
import co.egen.somch.lis.service.predicate.AnalyzerPredicate;
import co.egen.somch.lis.service.transform.AnalyzerTransformService;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.projection.ProjectionFactory;
import org.springframework.expression.spel.ast.Projection;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@Service
@AllArgsConstructor
public class AnalyzerServiceImpl implements AnalyzerService {

    private final AnalyzerRepository analyzerRepository;

    @Override
    public AnalyzerDto saveAnalyzer(AnalyzerDto analyzerDto) {
        Analyzer analyzer = analyzerRepository.save(AnalyzerTransformService.toAnalyzerDto(new Analyzer(), analyzerDto));
        return DtoToEntityConversionUtil.convert(analyzer, AnalyzerDto.class);
    }

    @Override
    public AnalyzerDto updateAnalyzer(AnalyzerDto analyzerDto) {
        Optional<Analyzer> analyzerOptional = analyzerRepository.findById(analyzerDto.getId());
        if(analyzerOptional.isEmpty()) {
            throw new NotFoundException(String.format("Analyzer is not found with id [%s]", analyzerDto.getId()));
        }
        AtomicReference<Analyzer> analyzerAtom = new AtomicReference<>();
        analyzerOptional.ifPresent(analyzer-> {
            analyzerAtom.set(analyzerRepository.save(AnalyzerTransformService.toAnalyzerDto(analyzerOptional.get(), analyzerDto)));
        });
        return AnalyzerTransformService.toAnalyzer(new AnalyzerDto(), analyzerAtom.get());
    }

    @Override
    public void delete(String id) {
        analyzerRepository.deleteById(id);
    }

    @Override
    public AnalyzerDto getByAnalyzerId(String id) {
        if(StringUtils.isBlank(id)) {
            throw new IllegalArgumentException(String.format("analyzerId cannot be empty [%s]",id));
        }
        Optional<Analyzer> analyzerOptional = analyzerRepository.findById(id);
        if(analyzerOptional.isEmpty()) {
            throw new NotFoundException(String.format("Analyzer is not found with id [%s]", id));
        }
        return AnalyzerTransformService.toAnalyzer(new AnalyzerDto(), analyzerOptional.get());
    }

    @Override
    public Page<AnalyzerDto> searchAnalyzer(AnalyzerDto analyzerDto) {
        if(analyzerDto==null) {
            throw new IllegalArgumentException("analyzerDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(analyzerDto.getOffset(), analyzerDto.getSize(), Sort.by("id").descending());
        Predicate analyzerPredicate = AnalyzerPredicate.searchAnalyzer(analyzerDto);
        return DtoToEntityConversionUtil.convertPage(analyzerRepository.findAll(analyzerPredicate, pageable), AnalyzerDto.class);
    }
}
