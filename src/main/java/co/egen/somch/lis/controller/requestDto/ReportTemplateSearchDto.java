package co.egen.somch.lis.controller.requestDto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ReportTemplateSearchDto extends SearchDto {
    private String testAttributeId;
}
