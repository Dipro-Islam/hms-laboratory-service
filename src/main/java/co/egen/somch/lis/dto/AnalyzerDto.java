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
//@JsonIdentityInfo(generator= ObjectIdGenerators.UUIDGenerator.class, property="id")
public class AnalyzerDto extends SearchDto {

    private String id;
    private String analyzerUid;
    private String analyzerName;

    //(0=by test name, 1=by test code)
    private Integer lisInterface;
    private List<AnalyzerAttributeDto> analyzerAttributeList;
}
