package co.egen.somch.lis.controller.requestDto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import co.egen.somch.lis.enums.LaboratoryLookupEnum;
import lombok.*;

import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LaboratoryLookupDetailSearchDto extends SearchDto {

  private String name;
  private String searchTerm;
  private List<LaboratoryLookupEnum> lookupEnumKeyList;

  private Boolean enabled;
}
