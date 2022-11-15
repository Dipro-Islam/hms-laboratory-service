package co.egen.somch.lis.proxy.registrationService;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.LaboratoryMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.controller.requestDto.EmployeeSearchDto;
import co.egen.somch.lis.dto.EmployeeDepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "registration-service", fallbackFactory = RegistrationAPIFallbackFactory.class,
        configuration = FeignProxyConfig.class)
public interface RegistrationAPI {

    @GetMapping(LaboratoryMicroServiceUsingFeignApi.RegistrationAPIGetEmployeeById)
    ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(@RequestParam("id") String id);

    @GetMapping(LaboratoryMicroServiceUsingFeignApi.RegistrationAPIGetEmployeeById)
    ResponseEntity<ApiResponse<EmployeeDto>> getEmployee(@RequestParam("id") String id);

    @PostMapping(LaboratoryMicroServiceUsingFeignApi.RegistrationAPISearchEmployee)
    ResponseEntity<ApiResponse<Page<EmployeeDto>>> getAllEmployee(@RequestBody EmployeeSearchDto employeeSearchDto);

    @PostMapping(LaboratoryMicroServiceUsingFeignApi.RegistrationGetAllEmployeeDepartmentByCurrentEmployee)
    ResponseEntity<ApiResponse<List<EmployeeDepartmentDto>>> departmentListByCurrentEmployee(@RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumKeyList);
}
