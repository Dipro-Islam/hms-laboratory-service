package co.egen.somch.lis.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class PatientTestResultEntrySaveDto {
    private List<PatientTestResultEntryItemDto> patientTestResultEntryItemDtoList;
    private String verifiedBy;
    private String finalizedBy;
    private String testMethod;
    private String comments;
    private String interpretation;
    private String preparedBy;
    private String patientTestDetailId;
}