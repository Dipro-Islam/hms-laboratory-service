package co.egen.somch.lis.dto;

import co.egen.somch.common.enums.billing_service.LisDepartmentEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestDetailSearchDto {

    private String search;
    private String testNameOrCodeParam;
    private List<LisDepartmentEnum> lisDepartmentEnums;
    private String prescriptionNcId;
}
