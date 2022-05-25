package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttributeDto extends SearchDto {

    private String id;
    @JsonIgnoreProperties({"analyzerAttributeList"})
    private AnalyzerDto analyzerDto;
    private String analyzerAttributeCode;
    private String analyzerName;
    private String resultUnit;
    private String normalRange;
    private List<AnalyzerAttributeMapDto> analyzerAttributeMapDtoList;
}
