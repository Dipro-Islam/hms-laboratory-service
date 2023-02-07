package co.egen.somch.lis.dto;

import co.egen.somch.lis.enums.ReportTemplateEnum;
import co.egen.somch.lis.request_dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.apache.xpath.operations.Bool;

import javax.persistence.Column;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestItemSearchDto extends SearchDto {

    private String globalSearchText;
    private String sampleId;
    private String departmentId;
    private String templateId;
    private String testItemName;
    private String code;

    private Boolean laboratoryInd;
    private Boolean pathologyInd;
    private Boolean bloodBankInd;

    private Boolean enabled;
}
