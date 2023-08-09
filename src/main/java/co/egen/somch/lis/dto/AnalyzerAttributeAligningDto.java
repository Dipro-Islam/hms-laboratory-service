package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttributeAligningDto {

    private String id;
    private AnalyzerDto analyzerDto;
    private String analyzerId;
    private String analyzerUid;
    private String analyzerName;
    private Boolean analyzerEnabled = true;
    private AnalyzerAttributeDto analyzerAttributeDto;
    private String analyzerAttributeId;
    private String analyzerAttributeUid;
    private String analyzerAttributeName;
    private Boolean analyzerAttributeEnabled = true;
    private TestItemDto testItemDto;
    private String testItemId;
    private String testItemName;
    private TestItemAttributeDto testItemAttributeDto;
    private String testAttributeId;
    private String testAttributeName;
    private Boolean enabled;
}
