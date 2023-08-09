package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.LisActionModeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttributeDto {

    private String id;
    private AnalyzerDto analyzerDto;
    private String analyzerId;
    private String analyzerUid;
    private String analyzerName;
    private Boolean analyzerEnabled = true;
    private String analyzerAttributeUid;
    private String analyzerAttributeName;
    @Enumerated(EnumType.STRING)
    private LisActionModeEnum lisActionModeEnumKey;
    private String resultUnit;
    private String normalRange;
    private Boolean enabled;
    private List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtoList;
}
