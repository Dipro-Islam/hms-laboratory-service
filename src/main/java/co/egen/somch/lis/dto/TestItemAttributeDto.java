package co.egen.somch.lis.dto;

import lombok.*;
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
    private Integer attributeSerialNo;
    private String attributeName;
    private Integer attributeGroupSerialNo;
    private TestItemAttributeGroupDto testItemAttributeGroupDto;
    private String attributeGroupId;
    private String defaultValue;
    private String resultUnit;
    private String normalRange;
    private Integer showInd;
    private Integer graphInd;
    private Integer hidePermanent;
    private Boolean enabled;
    private String measurementUnit;
    // todo need to add groupSequence property
}
