package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestTemplateSearchDto {

    private String templateName;
    private String reportTitle;
    private String reportPrintFile;
    private String resultEntryForm;
    private String globalSearchText;
}
