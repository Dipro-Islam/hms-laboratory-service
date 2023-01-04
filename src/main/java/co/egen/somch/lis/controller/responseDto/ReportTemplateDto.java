package co.egen.somch.lis.controller.responseDto;

import co.egen.somch.lis.dto.TestItemDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ReportTemplateDto {

    private String id;
    private String reportTemplateName;
    private Boolean enabled;
    private TestItemDto testItemDto;
    private String testItemId;
    private String reportText;
    private Boolean isDefault;
    private Boolean isSharable;
}
