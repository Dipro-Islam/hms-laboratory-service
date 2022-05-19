package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.TestItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttributeMapDto {

    private String id;
    private co.egen.somch.lis.entity.AnalyzerAttribute AnalyzerAttribute;
    private String analyzerAttributeId;
    private TestItem testItem;
    private String testItemId;
}
