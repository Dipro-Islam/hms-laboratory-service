package co.egen.somch.lis.service;

import co.egen.somch.common.dto.registration_service.LookupEnumDto;
import co.egen.somch.lis.enums.LaboratoryLookupEnum;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LaboratoryLookupEnumService {

  public List<LookupEnumDto> getAllLaboratoryLookupEnum() {

    return LaboratoryLookupEnum.getEnumListWithKeyAndValue().stream()
      .map(le -> new LookupEnumDto()
        .setLookupKey(le.getValue0())
        .setLookupName(le.getValue1())
        .setParentKey(null)
      )
      .collect(Collectors.toList());
  }

}
