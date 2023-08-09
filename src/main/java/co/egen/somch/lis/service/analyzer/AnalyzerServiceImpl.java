package co.egen.somch.lis.service.analyzer;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.repository.AnalyzerAttributeAligningRepository;
import co.egen.somch.lis.repository.AnalyzerAttributeRepository;
import co.egen.somch.lis.repository.AnalyzerRepository;
import co.egen.somch.lis.service.predicate.AnalyzerPredicate;
import co.egen.somch.lis.service.transform.AnalyzerTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@Service
@AllArgsConstructor
public class AnalyzerServiceImpl implements AnalyzerService {

  private final AnalyzerRepository analyzerRepository;
  private final AnalyzerAttributeRepository analyzerAttributeRepository;
  private final AnalyzerAttributeAligningRepository analyzerAttributeAligningRepository;

  @Override
  public AnalyzerDto saveAnalyzer(AnalyzerDto analyzerDto) {
    if (analyzerRepository.exists(AnalyzerPredicate.duplicateAnalyzerCheck(analyzerDto))) {
      throw new IllegalArgumentException(String.format("[%s] Analyzer UID already exist", analyzerDto.getAnalyzerUid()));
    }

    Analyzer analyzer = AnalyzerTransformService.toAnalyzer(new Analyzer(), analyzerDto);
    analyzerRepository.save(analyzer);
    return AnalyzerTransformService.toAnalyzerDto(new AnalyzerDto(), analyzer);
  }

  @Override
  public AnalyzerDto updateAnalyzer(AnalyzerDto analyzerDto) {
    Optional<Analyzer> analyzerOptional = analyzerRepository.findById(analyzerDto.getId());
    if (analyzerOptional.isEmpty()) {
      throw new UserInformException(String.format("Analyzer is not found with id [%s]", analyzerDto.getId()));
    }
    if (analyzerRepository.exists(AnalyzerPredicate.duplicateAnalyzerCheck(analyzerDto))) {
      throw new IllegalArgumentException(String.format("[%s] Analyzer UID already exist", analyzerDto.getAnalyzerUid()));
    }

    Analyzer analyzer = AnalyzerTransformService.toAnalyzer(analyzerOptional.get(), analyzerDto);
    analyzerRepository.save(analyzer);

    QAnalyzerAttribute qAnalyzerAttribute = QAnalyzerAttribute.analyzerAttribute;
    BooleanBuilder bb = new BooleanBuilder();
    bb.and(qAnalyzerAttribute.analyzerId.eq(analyzer.getId()));
    Iterator<AnalyzerAttribute> analyzerAttributeIterator = analyzerAttributeRepository.findAll(bb).iterator();
    while (analyzerAttributeIterator.hasNext()) {
      AnalyzerAttribute analyzerAttribute = analyzerAttributeIterator.next();
      analyzerAttribute.setAnalyzerUid(analyzer.getAnalyzerUid());
      analyzerAttribute.setAnalyzerName(analyzer.getAnalyzerName());
      analyzerAttribute.setAnalyzerEnabled(analyzer.getEnabled());
      analyzerAttributeRepository.save(analyzerAttribute);
    }

    QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;
    BooleanBuilder bb1 = new BooleanBuilder();
    bb1.and(qAnalyzerAttributeAligning.analyzerId.eq(analyzer.getId()));
    Iterator<AnalyzerAttributeAligning> analyzerAttributeAligningIterator = analyzerAttributeAligningRepository.findAll(bb1).iterator();
    while (analyzerAttributeAligningIterator.hasNext()) {
      AnalyzerAttributeAligning analyzerAttributeAligning = analyzerAttributeAligningIterator.next();
      analyzerAttributeAligning.setAnalyzerUid(analyzer.getAnalyzerUid());
      analyzerAttributeAligning.setAnalyzerName(analyzer.getAnalyzerName());
      analyzerAttributeAligning.setAnalyzerEnabled(analyzer.getEnabled());
      analyzerAttributeAligningRepository.save(analyzerAttributeAligning);
    }
    return AnalyzerTransformService.toAnalyzerDto(new AnalyzerDto(), analyzer);
  }

  @Override
  public void delete(String id) {

    analyzerRepository.deleteById(id);
  }

  @Override
  public AnalyzerDto getByAnalyzerId(String id) {
    if (StringUtils.isBlank(id)) {
      throw new UserInformException(String.format("analyzerId cannot be empty [%s]", id));
    }
    Optional<Analyzer> analyzerOptional = analyzerRepository.findById(id);
    if (analyzerOptional.isEmpty()) {
      throw new UserInformException(String.format("Analyzer is not found with id [%s]", id));
    }
    return AnalyzerTransformService.toAnalyzerDto(new AnalyzerDto(), analyzerOptional.get());
  }

  @Override
  public Page<AnalyzerDto> searchAnalyzer(AnalyzerDto analyzerDto) {
    if (analyzerDto == null) {
      throw new UserInformException("analyzerDto cannot be empty!");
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
    if (analyzerRepository.findByIdNotContainingAndAnalyzerName(analyzerDto.getId(), analyzerDto.getAnalyzerName()).isPresent())
      return true;
    return false;
  }

  public String analyzerSaveValidation(AnalyzerDto analyzerDto) {

    if (analyzerRepository.findFirstByAnalyzerName(analyzerDto.getAnalyzerName()).isPresent()) {
      return String.format("[%s] Analyzer name already exist", analyzerDto.getAnalyzerName());
    }
    if (analyzerRepository.findFirstByAnalyzerUid(analyzerDto.getAnalyzerUid()).isPresent()) {
      return String.format("[%s] Analyzer UID already exist", analyzerDto.getAnalyzerUid());
    }
    return null;
  }

  public String analyzerUpdateValidation(AnalyzerDto analyzerDto) {

    Optional<Analyzer> analyzerOptional = analyzerRepository.findById(analyzerDto.getId());
    if (analyzerOptional.isEmpty()) {
      throw new UserInformException(String.format("Analyzer is not found with id [%s]", analyzerDto.getId()));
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
