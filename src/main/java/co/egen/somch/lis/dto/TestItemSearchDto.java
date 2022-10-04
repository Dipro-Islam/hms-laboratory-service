package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.apache.xpath.operations.Bool;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestItemSearchDto {

    private String globalSearchText;
    private String sampleId;
    private String departmentId;
    private String templateId;
    private String testItemName;
    private Boolean enabled;
}
