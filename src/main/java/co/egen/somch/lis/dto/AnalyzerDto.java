package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.LisInterfaceEnum;
import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerDto extends SearchDto {

  private String id;
  private String analyzerUid;
  private String analyzerName;
  @Enumerated(EnumType.STRING)
  private LisInterfaceEnum lisInterfaceEnumKey;
  private Boolean enabled;
  private List<AnalyzerAttributeDto> analyzerAttributeList;
}
