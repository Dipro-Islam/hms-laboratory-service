package co.egen.somch.lis.controller.requestDto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ReportTemplateSearchDto extends SearchDto {
    private String testAttributeId;
}
