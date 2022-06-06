package co.egen.somch.lis.service.analyzerAttributeAligning;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import co.egen.somch.lis.entity.AnalyzerAttributeAligning;
import co.egen.somch.lis.repository.AnalyzerAttributeAligningRepository;
import co.egen.somch.lis.service.predicate.AnalyzerAttributeAligningPredicate;
import co.egen.somch.lis.service.transform.AnalyzerAttributeAligningTransformService;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@RequiredArgsConstructor
@Service
public class AnalyzerAttributeAligningServiceImpl implements AnalyzerAttributeAligningService {

    private final AnalyzerAttributeAligningRepository analyzerAttributeAligningRepository;

    @Override
    public AnalyzerAttributeAligningDto saveAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        AnalyzerAttributeAligning analyzerAttributeAligning = analyzerAttributeAligningRepository.save(AnalyzerAttributeAligningTransformService
                .toAnalyzerAttributeAligning(new AnalyzerAttributeAligning(), analyzerAttributeAligningDto));
        return AnalyzerAttributeAligningTransformService
                .toAnalyzerAttributeAligningDto( new AnalyzerAttributeAligningDto(),analyzerAttributeAligning);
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
    public Page<AnalyzerAttributeAligningDto> searchAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        if(analyzerAttributeAligningDto==null) {
            throw new IllegalArgumentException("analyzerAttributeAligningDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(analyzerAttributeAligningDto.getOffset(), analyzerAttributeAligningDto.getSize(), Sort.by("id").descending());
        Predicate analyzerAttributeAligningPredicate = AnalyzerAttributeAligningPredicate.searchAnalyzerAttributeAligning(analyzerAttributeAligningDto);
        return AnalyzerAttributeAligningTransformService.toAnalyzerAttributeAligningDtoPage(analyzerAttributeAligningRepository.findAll(analyzerAttributeAligningPredicate, pageable), pageable);
    }
}
