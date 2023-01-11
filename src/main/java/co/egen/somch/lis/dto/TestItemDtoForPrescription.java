package co.egen.somch.lis.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestItemDtoForPrescription {

    private String id;
    private String investigationId;
    private String investigationCode;
    private String investigationName;
    private String departmentType;
    private String departmentId;
    private String departmentName;
    private String branchId;

    private Boolean pathologyInd;
    private Boolean laboratoryInd;
    private Boolean bloodBankInd;

}
