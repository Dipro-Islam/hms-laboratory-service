package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.request_dto.SearchDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttributeAligningDto extends SearchDto {

    private String id;
    private AnalyzerAttributeDto analyzerAttributeDto;
    private String analyzerAttributeId;
    private TestItemDto testItemDto;
    private String testItemId;
}
