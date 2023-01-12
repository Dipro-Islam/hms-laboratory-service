package co.egen.somch.lis.controller.requestDto;

import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttributeSearchDto extends SearchDto {

  private String id;
  private String analyzerId;
  private String analyzerName;
  private String analyzerAttributeCode;
  private String analyzerAttributeName;
  private String resultUnit;
  private String normalRange;
  private Boolean enabled;
}
