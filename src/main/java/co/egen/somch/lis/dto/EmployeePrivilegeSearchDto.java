package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
// todo unused dto
public class EmployeePrivilegeSearchDto {

    private Integer verifiedInd;

    private Integer submitedInd;

    private Integer finalizedInd;
}
