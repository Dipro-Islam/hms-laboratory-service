package co.egen.somch.lis.service;

import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.lis.controller.requestDto.LaboratoryLookupDetailSearchDto;
import co.egen.somch.lis.controller.responseDto.LaboratoryLookupDetailByLookupEnumResponse;
import co.egen.somch.lis.dto.LaboratoryLookupDetailDto;
import co.egen.somch.lis.entity.LaboratoryLookupDetail;
import co.egen.somch.lis.entity.QLaboratoryLookupDetail;
import co.egen.somch.lis.repository.LaboratoryLookupDetailRepository;
import co.egen.somch.lis.service.common.EntityValidationService;
import co.egen.somch.lis.service.predicate.LaboratoryLookupDetailPredicateService;
import co.egen.somch.lis.service.transform.LaboratoryLookupDetailTransformService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class LaboratoryLookupDetailService extends BadRequestHandler {

  private final EntityManager entityManager;
  private final LaboratoryLookupDetailRepository laboratoryLookupDetailRepository;
  private final EntityValidationService entityValidationService;

  public LaboratoryLookupDetailDto save(LaboratoryLookupDetailDto laboratoryLookupDetailDto) {

    LaboratoryLookupDetail laboratoryLookupDetail = LaboratoryLookupDetailTransformService.toLaboratoryLookupDetail(laboratoryLookupDetailDto);
    laboratoryLookupDetail.setEnabled(laboratoryLookupDetailDto.getEnabled());
    LaboratoryLookupDetail lookupDetail = laboratoryLookupDetailRepository.save(laboratoryLookupDetail);
    LaboratoryLookupDetailDto dto = LaboratoryLookupDetailTransformService.toLaboratoryLookupDetailDto(lookupDetail);
    return dto;
  }

  public LaboratoryLookupDetailDto update(String id, LaboratoryLookupDetailDto laboratoryLookupDetailDto) {
    LaboratoryLookupDetail laboratoryLookupDetailFromDb = entityValidationService.validateLaboratoryLookupDetail(id);
    return LaboratoryLookupDetailTransformService.toLaboratoryLookupDetailDto(
      laboratoryLookupDetailRepository.save(
        LaboratoryLookupDetailTransformService.toLaboratoryLookupDetail(laboratoryLookupDetailDto)));
  }

  public List<LaboratoryLookupDetailByLookupEnumResponse<LaboratoryLookupDetailDto>>
  searchLaboratoryLookupDetailListByEnumKey(LaboratoryLookupDetailSearchDto laboratoryLookupDetailSearchDto) {
    Predicate predicate = LaboratoryLookupDetailPredicateService.searchPredicate(laboratoryLookupDetailSearchDto);
    final QLaboratoryLookupDetail ld = QLaboratoryLookupDetail.laboratoryLookupDetail;
    final JPAQuery<LaboratoryLookupDetail> query = new JPAQuery<>(entityManager);
    var laboratoryLookupDetailList = query.from(ld)
      .where(predicate)
      .fetch();

    return laboratoryLookupDetailSearchDto.getLookupEnumKeyList()
      .stream()
      .map(key -> LaboratoryLookupDetailTransformService.mapToLookupDetailByLookupEnumResponse(key, laboratoryLookupDetailList))
      .collect(Collectors.toList());
  }

  public Page<LaboratoryLookupDetailDto> searchLaboratoryLookupDetail(LaboratoryLookupDetailSearchDto laboratoryLookupDetailSearchDto) {
    Predicate predicate = LaboratoryLookupDetailPredicateService.searchPredicate(laboratoryLookupDetailSearchDto);
    Pageable pageable = PageRequest.of(laboratoryLookupDetailSearchDto.getPage(), laboratoryLookupDetailSearchDto.getSize(),
      Sort.by("createdDate").descending());
    var laboratoryLookupDetailPage = laboratoryLookupDetailRepository.findAll(predicate, pageable);
    var laboratoryLookupDetailDtoList = laboratoryLookupDetailPage.getContent().parallelStream()
      .map(LaboratoryLookupDetailTransformService::toLaboratoryLookupDetailDto)
      .collect(Collectors.toList());
    return new PageImpl<>(laboratoryLookupDetailDtoList, pageable, laboratoryLookupDetailPage.getTotalElements());
  }


}
