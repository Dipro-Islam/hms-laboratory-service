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
    String itemId;
    String attributeGroupName;
    String attributeName;
    String unit;
    String normalRange;
    String result;
    String result1;
    String result2;
    String result3;
    String patientTestDetailId;
    Integer showInd;

}