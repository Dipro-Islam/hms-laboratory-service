package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.TestItem;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
    private AnalyzerAttributeDto analyzerAttributeDto;
    private String analyzerAttributeId;
    private TestItem testItem;
    private String testItemId;
}
