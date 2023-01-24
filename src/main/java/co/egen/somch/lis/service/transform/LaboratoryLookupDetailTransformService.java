package co.egen.somch.lis.service.transform;

import co.egen.somch.common.dto.opd_service.OpdLookupDetailDto;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import co.egen.somch.lis.controller.responseDto.LaboratoryLookupDetailByLookupEnumResponse;
import co.egen.somch.lis.dto.LaboratoryLookupDetailDto;
import co.egen.somch.lis.entity.LaboratoryLookupDetail;
import co.egen.somch.lis.enums.LaboratoryLookupEnum;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class LaboratoryLookupDetailTransformService {


  public static LaboratoryLookupDetailDto toLaboratoryLookupDetailDto(LaboratoryLookupDetail laboratoryLookupDetail) {
    return new LaboratoryLookupDetailDto()
            .setId(laboratoryLookupDetail.getId())
            .setLaboratoryLookupEnumKey(Objects.nonNull(laboratoryLookupDetail.getLaboratoryLookupEnumKey()) ?  laboratoryLookupDetail.getLaboratoryLookupEnumKey() : null)
            .setLaboratoryLookupEnumValue(Objects.nonNull(laboratoryLookupDetail.getLaboratoryLookupEnumValue()) ? laboratoryLookupDetail.getLaboratoryLookupEnumValue() : null)
            .setName(Objects.nonNull(laboratoryLookupDetail.getName()) ? laboratoryLookupDetail.getName() : null)
            .setDescription(Objects.nonNull(laboratoryLookupDetail.getDescription()) ? laboratoryLookupDetail.getDescription() : null)
            .setSerialNo(Objects.nonNull(laboratoryLookupDetail.getSerialNo()) ? laboratoryLookupDetail.getSerialNo() : null)
            .setStatusEnumKey(Objects.nonNull(laboratoryLookupDetail.getStatusEnumKey()) ? laboratoryLookupDetail.getStatusEnumKey() : null)
            .setStatusEnumValue(Objects.nonNull(laboratoryLookupDetail.getStatusEnumValue()) ? laboratoryLookupDetail.getStatusEnumValue() : null)
            .setEnabled(laboratoryLookupDetail.getEnabled())
      ;
  }

  public static LaboratoryLookupDetail toLaboratoryLookupDetail(LaboratoryLookupDetailDto laboratoryLookupDetailDto) {
    return new LaboratoryLookupDetail()
            .setId(laboratoryLookupDetailDto.getId())
            .setLaboratoryLookupEnumKey(Objects.nonNull(laboratoryLookupDetailDto.getLaboratoryLookupEnumKey()) ? laboratoryLookupDetailDto.getLaboratoryLookupEnumKey() : null)
            .setLaboratoryLookupEnumValue(Objects.nonNull(laboratoryLookupDetailDto.getLaboratoryLookupEnumValue()) ? laboratoryLookupDetailDto.getLaboratoryLookupEnumValue() : null)
            .setName(Objects.nonNull(laboratoryLookupDetailDto.getName()) ? laboratoryLookupDetailDto.getName() : null)
            .setDescription(Objects.nonNull(laboratoryLookupDetailDto.getDescription()) ? laboratoryLookupDetailDto.getDescription() : null)
            .setSerialNo(Objects.nonNull(laboratoryLookupDetailDto.getSerialNo()) ? laboratoryLookupDetailDto.getSerialNo() : null)
            .setStatusEnumKey(Objects.nonNull(laboratoryLookupDetailDto.getStatusEnumKey()) ? laboratoryLookupDetailDto.getStatusEnumKey() : null)
            .setStatusEnumValue(Objects.nonNull(laboratoryLookupDetailDto.getStatusEnumValue()) ? laboratoryLookupDetailDto.getStatusEnumValue() : null)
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
