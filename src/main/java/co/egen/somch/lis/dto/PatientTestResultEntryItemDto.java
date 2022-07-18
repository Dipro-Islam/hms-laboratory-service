package co.egen.somch.lis.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class PatientTestResultEntryItemDto {
    String id;
    String attributeGroupName;
    String attributeName;
    String unit;
    String normalRange;
    String result;
    Integer showInd;
}