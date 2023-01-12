package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttributeDto {

    private String id;
    private AnalyzerDto analyzerDto;
    private String analyzerId;
    private String analyzerName;
    private String analyzerAttributeCode;
    private String analyzerAttributeName;
    private String resultUnit;
    private String normalRange;
    private Boolean enabled;
    private List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtoList;
}
