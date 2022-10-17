package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestTemplateSearchDto extends SearchDto {

  private String templateName;
  private String reportTitle;
  private String reportPrintFile;
  private String resultEntryForm;
  private String globalSearchText;
}
