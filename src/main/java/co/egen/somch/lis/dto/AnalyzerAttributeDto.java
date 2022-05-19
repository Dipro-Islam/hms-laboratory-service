package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.Analyzer;
import co.egen.somch.lis.entity.AnalyzerAttributeMap;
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
    private Analyzer analyzer;
    private String analyzerAttributeCode;
    private String analyzerName;
    private String resultUnit;
    private String normalRange;
    private List<AnalyzerAttributeMap> analyzerAttributeMapList;
}
