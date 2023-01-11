package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class ResultEntryFetchDto {
    private String departmentId;
    private String reportNcId;
    private Boolean reportGroup;
    private String patientTestDetailsId;

}
