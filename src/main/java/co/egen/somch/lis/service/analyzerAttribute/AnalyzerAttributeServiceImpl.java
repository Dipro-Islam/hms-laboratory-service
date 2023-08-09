package co.egen.somch.lis.service.analyzerAttribute;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.controller.requestDto.AnalyzerAttributeSearchDto;
import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import co.egen.somch.lis.entity.AnalyzerAttribute;
import co.egen.somch.lis.entity.AnalyzerAttributeAligning;
import co.egen.somch.lis.entity.QAnalyzerAttribute;
import co.egen.somch.lis.entity.QAnalyzerAttributeAligning;
import co.egen.somch.lis.projection.AnalyzerAttributeProjection;
import co.egen.somch.lis.projection.QAnalyzerAttributeProjection;
import co.egen.somch.lis.repository.AnalyzerAttributeAligningRepository;
import co.egen.somch.lis.repository.AnalyzerAttributeRepository;
import co.egen.somch.lis.service.predicate.AnalyzerAttributePredicate;
import co.egen.somch.lis.service.transform.AnalyzerAttributeTransformService;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AnalyzerAttributeServiceImpl implements AnalyzerAttributeService {
  private final ApiResponseEntityFactory apiResponseEntityFactory;
  private final AnalyzerAttributeRepository analyzerAttributeRepository;
  private final AnalyzerAttributeAligningRepository analyzerAttributeAligningRepository;

  private final EntityManager entityManager;

  @Override
  public AnalyzerAttributeDto saveAnalyzerAttribute(AnalyzerAttributeDto analyzerAttributeDto) {
    Predicate analyzerAttributePredicate = AnalyzerAttributePredicate.duplicateAnalyzerWithAnalyzerAttributeCheck(analyzerAttributeDto);
    if (analyzerAttributeRepository.exists(analyzerAttributePredicate)) {
      throw new UserInformException(String.format("Analyzer attribute [%s] and analyzer code [%s] already exist.", analyzerAttributeDto.getAnalyzerDto().getAnalyzerName(), analyzerAttributeDto.getAnalyzerAttributeUid()));
    }
    AnalyzerAttribute analyzerAttribute = AnalyzerAttributeTransformService.toAnalyzerAttribute(new AnalyzerAttribute(), analyzerAttributeDto);
    analyzerAttributeRepository.save(analyzerAttribute);
    return AnalyzerAttributeTransformService.toAnalyzerAttributeDto(new AnalyzerAttributeDto(), analyzerAttribute);
  }

  @Override
  public AnalyzerAttributeDto updateAnalyzerAttribute(AnalyzerAttributeDto analyzerAttributeDto) {
    Optional<AnalyzerAttribute> analyzerAttributeOptional = analyzerAttributeRepository.findById(analyzerAttributeDto.getId());
    if (analyzerAttributeOptional.isEmpty()) {
      throw new UserInformException(String.format("Analyzer Attribute is not found with id [%s]", analyzerAttributeDto.getId()));
    }

    Predicate analyzerAttributePredicate = AnalyzerAttributePredicate.duplicateAnalyzerWithAnalyzerAttributeCheck(analyzerAttributeDto);
    if (analyzerAttributeRepository.exists(analyzerAttributePredicate)) {
      throw new UserInformException(String.format("Analyzer attribute [%s] and analyzer code [%s] already exist.", analyzerAttributeDto.getAnalyzerDto().getAnalyzerName(), analyzerAttributeDto.getAnalyzerAttributeUid()));
    }
    AnalyzerAttribute analyzerAttribute = AnalyzerAttributeTransformService.toAnalyzerAttribute(analyzerAttributeOptional.get(), analyzerAttributeDto);
    analyzerAttributeRepository.save(analyzerAttribute);

    QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;
    BooleanBuilder bb1 = new BooleanBuilder();
    bb1.and(qAnalyzerAttributeAligning.analyzerAttributeId.eq(analyzerAttribute.getId()));
    Iterator<AnalyzerAttributeAligning> analyzerAttributeAligningIterator = analyzerAttributeAligningRepository.findAll(bb1).iterator();
    while (analyzerAttributeAligningIterator.hasNext()) {
      AnalyzerAttributeAligning analyzerAttributeAligning = analyzerAttributeAligningIterator.next();
      analyzerAttributeAligning.setAnalyzerAttributeUid(analyzerAttribute.getAnalyzerAttributeUid());
      analyzerAttributeAligning.setAnalyzerAttributeName(analyzerAttribute.getAnalyzerAttributeName());
      analyzerAttributeAligning.setAnalyzerAttributeEnabled(analyzerAttribute.getEnabled());
      analyzerAttributeAligningRepository.save(analyzerAttributeAligning);
    }

    return AnalyzerAttributeTransformService.toAnalyzerAttributeDto(new AnalyzerAttributeDto(), analyzerAttribute);
  }

  @Override
  public void delete(String id) {
    analyzerAttributeRepository.deleteById(id);
  }

  @Override
  public AnalyzerAttributeDto getByAnalyzerAttributeId(String id) {
    if (StringUtils.isBlank(id)) {
      throw new UserInformException(String.format("analyzerAttributeId cannot be empty [%s]", id));
    }
    Optional<AnalyzerAttribute> analyzerAttributeOptional = analyzerAttributeRepository.findById(id);
    if (analyzerAttributeOptional.isEmpty()) {
      throw new UserInformException(String.format("Analyzer Attribute is not found with id [%s]", id));
    }
    return AnalyzerAttributeTransformService.toAnalyzerAttributeDto(new AnalyzerAttributeDto(), analyzerAttributeOptional.get());
  }

  @Override
  public List<AnalyzerAttributeProjection> findListByAnalyzerId(String id) {
    if (StringUtils.isBlank(id)) {
      throw new UserInformException(String.format("analyzer Id cannot be empty [%s]", id));
    }
    Predicate analyzerAttributePredicate = AnalyzerAttributePredicate.searchAnalyzerAttributeByAnalyzerId(id);

    final QAnalyzerAttribute qAnalyzerAttribute = QAnalyzerAttribute.analyzerAttribute;

    final JPAQuery<AnalyzerAttribute> query = new JPAQuery<>(entityManager);
    query.from(qAnalyzerAttribute).where(analyzerAttributePredicate);

    List<AnalyzerAttributeProjection> analyzerAttributeAligningProjectionList =
        query.select(new QAnalyzerAttributeProjection(qAnalyzerAttribute.id, qAnalyzerAttribute.analyzerAttributeUid,
            qAnalyzerAttribute.analyzerAttributeName
        )).fetch();

    return analyzerAttributeAligningProjectionList;

  }

  @Override
  public Page<AnalyzerAttributeDto> searchAnalyzerAttribute(AnalyzerAttributeSearchDto analyzerAttributeSearchDto) {
    if (analyzerAttributeSearchDto == null) {
      throw new UserInformException("analyzerAttributeSearchDto cannot be empty!");
    }
    Pageable pageable = PageRequest.of(analyzerAttributeSearchDto.getPage(), analyzerAttributeSearchDto.getSize(), Sort.by("createdDate").descending());
    Predicate analyzerAttributePredicate = AnalyzerAttributePredicate.searchAnalyzerAttribute(analyzerAttributeSearchDto);
    return AnalyzerAttributeTransformService.toAnalyzerAttributeDtoPage(analyzerAttributeRepository.findAll(analyzerAttributePredicate, pageable), pageable);
  }

  @Override
  public List<AnalyzerAttributeDto> findAllAnalyzerAttribute(Boolean enabled) {
    return AnalyzerAttributeTransformService.toAnalyzerAttributeDtoList(analyzerAttributeRepository.findAllByEnabled(enabled), new ArrayList<>());
  }

  @Override
  public boolean isAlreadyAnalyzerAttributeExistByAnalyzerName(String attributeName) {
    if (analyzerAttributeRepository.findByAnalyzerAttributeName(attributeName).isPresent()) {
      return true;
    }
    return false;
  }

  @Override
  public boolean isAlreadyAnalyzerAttributeExistByAnalyzerDto(AnalyzerAttributeDto analyzerAttributeDto) {
    if (analyzerAttributeRepository.findByIdNotContainingAndAnalyzerAttributeName(analyzerAttributeDto.getId(), analyzerAttributeDto.getAnalyzerAttributeName()).isPresent()) {
      return true;
    }
    return false;
  }

  public String analyzerSaveValidation(AnalyzerAttributeDto analyzerAttributeDto) {

//        if (analyzerAttributeRepository.findFirstByAnalyzerAttributeCode(analyzerAttributeDto.getAnalyzerAttributeCode()).isPresent()) {
//            throw new UserInformException(String.format("[%s] Analyzer attribute code already exist", analyzerAttributeDto.getAnalyzerAttributeCode()));
//        }
//        if (analyzerAttributeRepository.findFirstByAnalyzerAttributeName(analyzerAttributeDto.getAnalyzerAttributeName()).isPresent()) {
//            throw new UserInformException(String.format("[%s] Analyzer attribute name already exist", analyzerAttributeDto.getAnalyzerAttributeName()));
//        }
    return null;
  }

  public String analyzerUpdateValidation(AnalyzerAttributeDto analyzerAttributeDto) {

//        Optional<AnalyzerAttribute> analyzerAttributeOptional = analyzerAttributeRepository.findById(analyzerAttributeDto.getId());
//        if (analyzerAttributeOptional.isEmpty()) {
//            throw new UserInformException(String.format("Analyzer Attribute is not found with id [%s]", analyzerAttributeDto.getId()));
//        }
//
//        if (analyzerAttributeRepository.findFirstByAnalyzerAttributeName(analyzerAttributeDto.getAnalyzerAttributeName()).isPresent() &&
//                !analyzerAttributeDto.getAnalyzerAttributeName().equals(analyzerAttributeOptional.get().getAnalyzerAttributeName())) {
//            throw new UserInformException(String.format("[%s] Analyzer attribute name already exist", analyzerAttributeOptional.get().getAnalyzerAttributeName()));
//        }
//        if (analyzerAttributeRepository.findFirstByAnalyzerAttributeCode(analyzerAttributeDto.getAnalyzerAttributeCode()).isPresent() &&
//                !analyzerAttributeDto.getAnalyzerAttributeCode().equals(analyzerAttributeOptional.get().getAnalyzerAttributeCode())) {
//            throw new UserInformException(String.format("[%s] Analyzer attribute code already exist", analyzerAttributeOptional.get().getAnalyzerAttributeCode()));
//        }
    return null;

  }
}
