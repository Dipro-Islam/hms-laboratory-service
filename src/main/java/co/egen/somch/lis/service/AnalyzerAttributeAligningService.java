package co.egen.somch.lis.service;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.lis.controller.requestDto.AnalyzerAttributeAligningSearchDto;
import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.repository.AnalyzerAttributeAligningRepository;
import co.egen.somch.lis.service.predicate.AnalyzerAttributeAligningPredicate;
import co.egen.somch.lis.service.transform.AnalyzerAttributeAligningTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class AnalyzerAttributeAligningService {

  private final AnalyzerAttributeAligningRepository analyzerAttributeAligningRepository;
  private final EntityManager entityManager;


  public AnalyzerAttributeAligningDto saveAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
    Predicate predicate = AnalyzerAttributeAligningPredicate.duplicateAnalyzerAttributeAligningCheck(analyzerAttributeAligningDto);
    if (analyzerAttributeAligningRepository.exists(predicate)) {
      throw new UserInformException(String.format("Analyzer Attribute [%s] and Test Attribute [%s] are already aligned."
          , analyzerAttributeAligningDto.getAnalyzerAttributeDto().getAnalyzerAttributeName()
          , analyzerAttributeAligningDto.getTestItemAttributeDto().getAttributeName()));
    }
    AnalyzerAttributeAligning analyzerAttributeAligning = AnalyzerAttributeAligningTransformService
        .toAnalyzerAttributeAligning(new AnalyzerAttributeAligning(), analyzerAttributeAligningDto);
    analyzerAttributeAligningRepository.save(analyzerAttributeAligning);
    return AnalyzerAttributeAligningTransformService.toAnalyzerAttributeAligningDto(new AnalyzerAttributeAligningDto(), analyzerAttributeAligning);
  }


  public AnalyzerAttributeAligningDto updateAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
    Optional<AnalyzerAttributeAligning> analyzerAttributeAligningOptional = analyzerAttributeAligningRepository.findById(analyzerAttributeAligningDto.getId());
    if (!analyzerAttributeAligningOptional.isPresent()) {
      throw new UserInformException(String.format("Analyzer Attribute Aligning is not found with id [%s]", analyzerAttributeAligningDto.getId()));
    }
    Predicate predicate = AnalyzerAttributeAligningPredicate.duplicateAnalyzerAttributeAligningCheck(analyzerAttributeAligningDto);
    if (analyzerAttributeAligningRepository.exists(predicate)) {
      throw new UserInformException(String.format("Analyzer Attribute [%s] and Test Attribute [%s] are already aligned."
          , analyzerAttributeAligningDto.getAnalyzerAttributeDto().getAnalyzerAttributeName()
          , analyzerAttributeAligningDto.getTestItemAttributeDto().getAttributeName()));
    }
    AnalyzerAttributeAligning analyzerAttributeAligning = AnalyzerAttributeAligningTransformService
        .toAnalyzerAttributeAligning(analyzerAttributeAligningOptional.get(), analyzerAttributeAligningDto);
    analyzerAttributeAligningRepository.save(analyzerAttributeAligning);

    return AnalyzerAttributeAligningTransformService.toAnalyzerAttributeAligningDto(new AnalyzerAttributeAligningDto(), analyzerAttributeAligning);
  }


  public void delete(String id) {

    analyzerAttributeAligningRepository.deleteById(id);
  }


  public AnalyzerAttributeAligningDto getByAnalyzerAttributeAligningId(String id) {
    if (StringUtils.isBlank(id)) {
      throw new IllegalArgumentException(String.format("analyzerAttributeAligningId cannot be empty [%s]", id));
    }
    Optional<AnalyzerAttributeAligning> analyzerAttributeAligningOptional = analyzerAttributeAligningRepository.findById(id);
    if (analyzerAttributeAligningOptional.isEmpty()) {
      throw new UserInformException(String.format("Analyzer Attribute Aligning is not found with id [%s]", id));
    }
    return AnalyzerAttributeAligningTransformService
        .toAnalyzerAttributeAligningDto(new AnalyzerAttributeAligningDto(), analyzerAttributeAligningOptional.get());
  }


  public Page<AnalyzerAttributeAligningDto> searchAnalyzerAttributeAligning(AnalyzerAttributeAligningSearchDto
                                                                                analyzerAttributeAligningSearchDto) {
    if (analyzerAttributeAligningSearchDto == null) {
      throw new IllegalArgumentException("analyzerAttributeAligningDto cannot be empty!");
    }
    Pageable pageable = PageRequest.of(analyzerAttributeAligningSearchDto.getPage(),
        analyzerAttributeAligningSearchDto.getSize(), Sort.by("createdDate").descending());
    Predicate analyzerAttributeAligningPredicate = AnalyzerAttributeAligningPredicate
        .searchAnalyzerAttributeAligning(analyzerAttributeAligningSearchDto);

    final QAnalyzerAttributeAligning qAnalyzerAttributeAligning = QAnalyzerAttributeAligning.analyzerAttributeAligning;
    final QAnalyzerAttribute qAnalyzerAttribute = QAnalyzerAttribute.analyzerAttribute;
    final QTestItemAttribute qTestItemAttribute = QTestItemAttribute.testItemAttribute;
    final QTestItem qTestItem = QTestItem.testItem;


    final JPAQuery<AnalyzerAttributeAligning> query = new JPAQuery<>(entityManager);
    var analyzerAttributeAligningList = query.from(qAnalyzerAttributeAligning)
        .leftJoin(qAnalyzerAttributeAligning.analyzerAttribute, qAnalyzerAttribute).fetchJoin()
        .leftJoin(qAnalyzerAttributeAligning.testItemAttribute, qTestItemAttribute).fetchJoin()
        .leftJoin(qTestItemAttribute.testItem, qTestItem).fetchJoin()
        .where(analyzerAttributeAligningPredicate)
        .orderBy(qAnalyzerAttributeAligning.createdDate.desc())
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset()).fetch();
    List<AnalyzerAttributeAligningDto> attributeAligningDtoList = analyzerAttributeAligningList.stream()
        .map(analyzerAttributeAligning ->
            AnalyzerAttributeAligningTransformService
                .toAnalyzerAttributeAligningDto(new AnalyzerAttributeAligningDto(), analyzerAttributeAligning))
        .collect(Collectors.toList());

    return new PageImpl<>(attributeAligningDtoList, pageable, query.fetchCount());
  }
}
