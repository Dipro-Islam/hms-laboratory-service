package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.controller.requestDto.LaboratoryLookupDetailSearchDto;
import co.egen.somch.lis.entity.QLaboratoryLookupDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

public class LaboratoryLookupDetailPredicateService {

  private final static QLaboratoryLookupDetail qLaboratoryLookupDetail = QLaboratoryLookupDetail.laboratoryLookupDetail;

  public static Predicate searchPredicate(LaboratoryLookupDetailSearchDto laboratoryLookupDetailSearchDto) {
    BooleanBuilder b = new BooleanBuilder();

    if (StringUtils.isNotBlank(laboratoryLookupDetailSearchDto.getName())) {
      b.and(qLaboratoryLookupDetail.name.containsIgnoreCase(laboratoryLookupDetailSearchDto.getName()));
    }
    if (!CollectionUtils.isEmpty(laboratoryLookupDetailSearchDto.getLookupEnumKeyList())) {
      b.and(qLaboratoryLookupDetail.laboratoryLookupEnumKey.in(laboratoryLookupDetailSearchDto.getLookupEnumKeyList()));
    }
    return b;
  }

}
