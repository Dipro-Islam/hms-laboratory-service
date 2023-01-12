package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestItemAttributeDto {

    private String id;
    private TestItemDto testItemDto;
    private String testItemId;
    private String testItemName;
    private Integer attributeSerialNo;
    private String attributeName;
    private Integer attributeGroupSerialNo;
    private TestItemAttributeGroupDto testItemAttributeGroupDto;
    private String attributeGroupId;
    private String defaultValue;
    private String resultUnit;
    private String normalRange;
    private Boolean showInd;
    private Boolean groupInd;
    private Boolean enabled;
    private String measurementUnit;
    private Integer groupSequence;
}
