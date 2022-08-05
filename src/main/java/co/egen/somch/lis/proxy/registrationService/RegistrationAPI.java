package co.egen.somch.lis.proxy.registrationService;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.service.ProxyConfiguration;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "registration-service", fallbackFactory = RegistrationAPIFallbackFactory.class,
        configuration = ProxyConfiguration.class)
public interface RegistrationAPI {
    String API_PATH_PREFIX = "/api/v1/registration";

    @GetMapping(API_PATH_PREFIX + "/employee/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(@PathVariable("id") String id);
}
