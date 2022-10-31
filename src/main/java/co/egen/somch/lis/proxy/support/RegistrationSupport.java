package co.egen.somch.lis.proxy.support;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.controller.requestDto.EmployeeSearchDto;
import co.egen.somch.lis.dto.EmployeeDepartmentDto;
import co.egen.somch.lis.proxy.registrationService.RegistrationAPI;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RegistrationSupport {
    private final RegistrationAPI registrationAPI;

    public EmployeeDto getEmployeeById(String id) {
        ApiResponse<EmployeeDto> apiRes = registrationAPI.getEmployeeById(id).getBody();
        assert apiRes != null;
        return apiRes.getData();
    }

    public String getEmployeeName(String id){
        ApiResponse<EmployeeDto> apiResponse=registrationAPI.getEmployee(id).getBody();
        assert apiResponse != null;
        return apiResponse.getData().getFullName();
    }

    public List<EmployeeDto> getEmployeeList(){
        EmployeeSearchDto dto=new EmployeeSearchDto();
        ApiResponse<Page<EmployeeDto>> apiResponse=registrationAPI.getAllEmployee(dto).getBody();

        assert apiResponse != null;
        return apiResponse.getData().getContent();
    }

    public List<EmployeeDepartmentDto> getEmployeeDepartmentList(List<ResourceWiseAccessEnum> resourceWiseAccessEnumKeyList){
        ApiResponse<List<EmployeeDepartmentDto>> apiResponse = registrationAPI.departmentListByCurrentEmployee(resourceWiseAccessEnumKeyList).getBody();

        assert apiResponse != null;
        return apiResponse.getData();
    }
}
