package co.egen.somch.lis.service.analyzer;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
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
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@Service
@AllArgsConstructor
public class AnalyzerServiceImpl implements AnalyzerService {

    private final AnalyzerRepository analyzerRepository;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @Override
    public AnalyzerDto saveAnalyzer(AnalyzerDto analyzerDto) {

        if (analyzerRepository.findFirstByAnalyzerName(analyzerDto.getAnalyzerName()).isPresent()) {
            throw new IllegalArgumentException(String.format("[%s] Analyzer name already exist", analyzerDto.getAnalyzerName()));
        }
        if (analyzerRepository.findFirstByAnalyzerUid(analyzerDto.getAnalyzerUid()).isPresent()) {
            throw new IllegalArgumentException(String.format("[%s] Analyzer UID already exist", analyzerDto.getAnalyzerUid()));
        }

        Analyzer analyzer = analyzerRepository.save(AnalyzerTransformService.toAnalyzer(new Analyzer(), analyzerDto));
        analyzer.setEnabled(analyzerDto.getEnabled());
        return AnalyzerTransformService.toAnalyzerDto(new AnalyzerDto(), analyzer);
    }

    @Override
    public AnalyzerDto updateAnalyzer(AnalyzerDto analyzerDto) {
        Optional<Analyzer> analyzerOptional = analyzerRepository.findById(analyzerDto.getId());
        if (analyzerOptional.isEmpty()) {
            throw new NotFoundException(String.format("Analyzer is not found with id [%s]", analyzerDto.getId()));
        }
        if (analyzerRepository.findFirstByAnalyzerName(analyzerDto.getAnalyzerName()).isPresent() &&
                !analyzerDto.getAnalyzerName().equals(analyzerOptional.get().getAnalyzerName())) {
            throw new IllegalArgumentException(String.format("[%s] Analyzer name already exist", analyzerDto.getAnalyzerName()));
        }
        if (analyzerRepository.findFirstByAnalyzerUid(analyzerDto.getAnalyzerUid()).isPresent() &&
                !analyzerDto.getAnalyzerUid().equals(analyzerOptional.get().getAnalyzerUid())) {
            throw new IllegalArgumentException(String.format("[%s] Analyzer UID already exist", analyzerDto.getAnalyzerUid()));
        }
        AtomicReference<Analyzer> analyzerAtom = new AtomicReference<>();
        analyzerOptional.ifPresent(analyzer -> {
            Analyzer analyzer1 = AnalyzerTransformService.toAnalyzer(analyzerOptional.get(), analyzerDto);
            analyzer1.setEnabled(analyzerDto.getEnabled());
            analyzerAtom.set(analyzerRepository.save(analyzer1));
        });
        return AnalyzerTransformService.toAnalyzerDto(new AnalyzerDto(), analyzerAtom.get());
    }

    @Override
    public void delete(String id) {
        analyzerRepository.deleteById(id);
    }

    @Override
    public AnalyzerDto getByAnalyzerId(String id) {
        if (StringUtils.isBlank(id)) {
            throw new IllegalArgumentException(String.format("analyzerId cannot be empty [%s]", id));
        }
        Optional<Analyzer> analyzerOptional = analyzerRepository.findById(id);
        if (analyzerOptional.isEmpty()) {
            throw new NotFoundException(String.format("Analyzer is not found with id [%s]", id));
        }
        return AnalyzerTransformService.toAnalyzerDto(new AnalyzerDto(), analyzerOptional.get());
    }

    @Override
    public Page<AnalyzerDto> searchAnalyzer(AnalyzerDto analyzerDto) {
        if (analyzerDto == null) {
            throw new IllegalArgumentException("analyzerDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(analyzerDto.getPage(), analyzerDto.getSize(), Sort.by("createdDate").descending());
        Predicate analyzerPredicate = AnalyzerPredicate.searchAnalyzer(analyzerDto);
        return AnalyzerTransformService.toAnalyzerDtoPage(analyzerRepository.findAll(analyzerPredicate, pageable), pageable);
    }

    @Override
    public List<AnalyzerDto> findAllAnalyzer(Boolean enabled) {
        return AnalyzerTransformService.toAnalyzerDtoList(analyzerRepository.findAllByEnabled(enabled), new ArrayList<>());
    }

    @Override
    public boolean isAlreadyAnalyzerAvailable(String analyzerName) {
        if (analyzerRepository.findByAnalyzerName(analyzerName).isPresent()) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isAlreadyAnalyzerAvailable(AnalyzerDto analyzerDto) {
        if(analyzerRepository.findByIdNotContainingAndAnalyzerName(analyzerDto.getId(), analyzerDto.getAnalyzerName()).isPresent()) return true;
        return false;
    }

    public String  analyzerSaveValidation(AnalyzerDto analyzerDto) {

        if (analyzerRepository.findFirstByAnalyzerName(analyzerDto.getAnalyzerName()).isPresent()) {
            return String.format("[%s] Analyzer name already exist", analyzerDto.getAnalyzerName());
        }
        if (analyzerRepository.findFirstByAnalyzerUid(analyzerDto.getAnalyzerUid()).isPresent()) {
            return String.format("[%s] Analyzer UID already exist", analyzerDto.getAnalyzerUid());
        }
        return null;
    }

    public String  analyzerUpdateValidation(AnalyzerDto analyzerDto) {

        Optional<Analyzer> analyzerOptional = analyzerRepository.findById(analyzerDto.getId());
        if (analyzerOptional.isEmpty()) {
            throw new NotFoundException(String.format("Analyzer is not found with id [%s]", analyzerDto.getId()));
        }
        if (analyzerRepository.findFirstByAnalyzerName(analyzerDto.getAnalyzerName()).isPresent() &&
                !analyzerDto.getAnalyzerName().equalsIgnoreCase(analyzerOptional.get().getAnalyzerName())) {
            return String.format("[%s] Analyzer name already exist", analyzerDto.getAnalyzerName());
        }
        if (analyzerRepository.findFirstByAnalyzerUid(analyzerDto.getAnalyzerUid()).isPresent() &&
                !analyzerDto.getAnalyzerUid().equalsIgnoreCase(analyzerOptional.get().getAnalyzerUid())) {
            return String.format("[%s] Analyzer UID already exist", analyzerDto.getAnalyzerUid());
        }
        return null;

    }
}
