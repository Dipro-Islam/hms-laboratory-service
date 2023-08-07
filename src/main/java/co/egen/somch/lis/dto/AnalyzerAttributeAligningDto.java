package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.Analyzer;
import co.egen.somch.lis.entity.AnalyzerAttribute;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestItemAttribute;
import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.*;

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
    private AnalyzerAttributeDto analyzerAttributeDto;
    private String analyzerAttributeId;
    private String analyzerAttributeUid;
    private String analyzerAttributeName;
    private TestItemDto testItemDto;
    private String testItemId;
    private String testItemName;
    private TestItemAttributeDto testItemAttributeDto;
    private String testAttributeId;
    private String testAttributeName;
    private Boolean enabled;
}
