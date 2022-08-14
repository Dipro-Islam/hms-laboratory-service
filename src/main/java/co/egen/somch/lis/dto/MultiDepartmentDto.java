package co.egen.somch.lis.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MultiDepartmentDto {
    private String id;

    private String masterDepartmentId;

    private String secondary_department_id;

    private String signatory_doctor_id;
}
