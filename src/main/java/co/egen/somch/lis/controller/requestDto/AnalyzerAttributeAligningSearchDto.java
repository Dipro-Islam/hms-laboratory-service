package co.egen.somch.lis.controller.requestDto;


import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttributeAligningSearchDto extends SearchDto {

  private String id;
  private String analyzerAttributeId;
  private String testItemAttributeId;

  private Boolean enabled;
}
