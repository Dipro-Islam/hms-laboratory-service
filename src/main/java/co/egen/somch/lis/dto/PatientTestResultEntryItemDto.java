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
    private String id;
    private String itemId;
    private String attributeGroupName;
    private String attributeGroupId;
    private String attributeName;
    private Integer attributeSerialNo;
    private String unit;
    private String normalRange;
    private String result;
    private String result1;
    private String result2;
    private String result3;
    private String patientTestDetailId;
    private Boolean showInd;
}