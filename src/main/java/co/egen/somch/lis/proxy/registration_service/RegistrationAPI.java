package co.egen.somch.lis.proxy.registration_service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.service.ProxyConfiguration;
import co.egen.somch.lis.proxy.registration_service.dto.EmployeeSearchDto;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "registration-service", fallbackFactory = RegistrationAPIFallbackFactory.class,
        configuration = ProxyConfiguration.class)
public interface RegistrationAPI {

    @PutMapping("/api/v1/registration/employee/search")
    ResponseEntity<ApiResponse<Page<EmployeeDto>>> getEmployeeList(@RequestBody EmployeeSearchDto employeeSearchDto);


}
