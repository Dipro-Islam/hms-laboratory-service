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
    private AnalyzerDto analyzerDto;
    private String analyzerAttributeCode;
    private String analyzerAttributeName;
    private String resultUnit;
    private String normalRange;
    private List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtoList;
}
