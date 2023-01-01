package co.egen.somch.lis.controller.responseDto;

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
    private Boolean isDefault;
    private Boolean isSharable;

    // todo need to add testItemId, reportText, userId properties
}
