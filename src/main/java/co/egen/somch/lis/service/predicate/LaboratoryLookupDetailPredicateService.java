package co.egen.somch.lis.service.predicate;

import co.egen.somch.lis.controller.requestDto.LaboratoryLookupDetailSearchDto;
import co.egen.somch.lis.entity.QLaboratoryLookupDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

public class LaboratoryLookupDetailPredicateService {

  private final static QLaboratoryLookupDetail qLaboratoryLookupDetail = QLaboratoryLookupDetail.laboratoryLookupDetail;

  public static Predicate searchPredicate(LaboratoryLookupDetailSearchDto laboratoryLookupDetailSearchDto) {
    BooleanBuilder b = new BooleanBuilder();

    if (StringUtils.isNotBlank(laboratoryLookupDetailSearchDto.getName())) {
      b.or(qLaboratoryLookupDetail.name.containsIgnoreCase(laboratoryLookupDetailSearchDto.getName()));
    }
    if (CollectionUtils.isNotEmpty(laboratoryLookupDetailSearchDto.getLookupEnumKeyList())) {
      b.or(qLaboratoryLookupDetail.laboratoryLookupEnumKey.in(laboratoryLookupDetailSearchDto.getLookupEnumKeyList()));
    }
    return b;
  }

}
