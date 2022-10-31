package co.egen.somch.lis.proxy.registrationService;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.controller.requestDto.EmployeeSearchDto;
import co.egen.somch.lis.dto.EmployeeDepartmentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "registration-service", fallbackFactory = RegistrationAPIFallbackFactory.class,
        configuration = FeignProxyConfig.class)
public interface RegistrationAPI {
    String API_PATH_PREFIX = "/api/v1/registration";

    @GetMapping(API_PATH_PREFIX + "/employee/{id}")
    ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(@PathVariable("id") String id);

    @GetMapping("/api/v1/registration/employee/{id}")
    ResponseEntity<ApiResponse<EmployeeDto>> getEmployee(@PathVariable("id") String id);

    @PostMapping("/api/v1/registration/employee/search")
    ResponseEntity<ApiResponse<Page<EmployeeDto>>> getAllEmployee(@RequestBody EmployeeSearchDto employeeSearchDto);

    @PostMapping("/api/v1/registration/employee-resource-wise-access/departmentListByCurrentEmployee")
    ResponseEntity<ApiResponse<List<EmployeeDepartmentDto>>> departmentListByCurrentEmployee(@RequestBody List<ResourceWiseAccessEnum> resourceWiseAccessEnumKeyList);
}
