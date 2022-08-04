package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ReportTemplateDetailDto {
    private String id;
    private String reportTemplateName;
    private String testAttributeId;
    private String reportText;
    private Boolean enabled;
    private Boolean isDefault;
    private Boolean isSharable;
}
