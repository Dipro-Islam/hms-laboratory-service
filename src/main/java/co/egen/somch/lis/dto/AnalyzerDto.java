package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.AnalyzerAttribute;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
public class AnalyzerDto {

    private String id;
    private String analyzerUid;
    private String analyzerName;

    //(0=by test name, 1=by test code)
    private Integer lisInterface;
    private List<AnalyzerAttribute> analyzerAttributeList;
}
