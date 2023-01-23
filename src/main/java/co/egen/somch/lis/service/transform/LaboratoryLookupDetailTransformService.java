package co.egen.somch.lis.service.transform;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import co.egen.somch.lis.controller.responseDto.LaboratoryLookupDetailByLookupEnumResponse;
import co.egen.somch.lis.dto.LaboratoryLookupDetailDto;
import co.egen.somch.lis.entity.LaboratoryLookupDetail;
import co.egen.somch.lis.enums.LaboratoryLookupEnum;

import java.util.List;
import java.util.stream.Collectors;

public class LaboratoryLookupDetailTransformService {


  public static LaboratoryLookupDetailDto toLaboratoryLookupDetailDto(LaboratoryLookupDetail laboratoryLookupDetail) {
    return new LaboratoryLookupDetailDto()
      .setId(laboratoryLookupDetail.getId())
      ;
  }

  public static LaboratoryLookupDetail toLaboratoryLookupDetail(LaboratoryLookupDetailDto laboratoryLookupDetailDto) {
    return new LaboratoryLookupDetail()
      .setId(laboratoryLookupDetailDto.getId())
      ;
  }

  public static LaboratoryLookupDetailByLookupEnumResponse<LaboratoryLookupDetailDto> mapToLookupDetailByLookupEnumResponse(
    LaboratoryLookupEnum key, List<LaboratoryLookupDetail> lookupDetailList) {

    var lookupDetailByLookupEnumResponse = new LaboratoryLookupDetailByLookupEnumResponse<LaboratoryLookupDetailDto>();

    lookupDetailByLookupEnumResponse.setKey(key);
    lookupDetailByLookupEnumResponse.setList(
      lookupDetailList.stream()
        .filter(l -> l.getLaboratoryLookupEnumKey().equals(key))
        .map(LaboratoryLookupDetailTransformService::toLaboratoryLookupDetailDto)
        //.sorted(Comparator.comparing(LaboratoryLookupDetailDto::getSerialNo))
        .collect(Collectors.toList()));

    return lookupDetailByLookupEnumResponse;
  }

}
