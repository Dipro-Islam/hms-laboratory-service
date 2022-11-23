package co.egen.somch.lis.dto;

import co.egen.somch.common.enums.billing_service.LisDepartmentEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class TestDetailBillingRequestDto {
    private List<String> ids;
    private List<LisDepartmentEnum> lisDepartmentEnums;
    private List<String> testDepartmentIds;
}
