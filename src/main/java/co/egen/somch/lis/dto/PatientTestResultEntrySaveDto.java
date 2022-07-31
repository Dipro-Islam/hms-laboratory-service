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
    List<PatientTestResultEntryItemDto> patientTestResultEntryItemDtoList;
    String verifiedBy;
    String finalizedBy;
    String testMethod;
    String comments;
    String interpretation;
    String preparedBy;
    String patientTestDetailId;
}