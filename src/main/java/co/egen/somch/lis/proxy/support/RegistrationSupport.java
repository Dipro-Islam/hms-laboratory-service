package co.egen.somch.lis.proxy.support;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.proxy.registrationService.RegistrationAPI;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RegistrationSupport {
    private final RegistrationAPI registrationAPI;

    public EmployeeDto getEmployeeById(String id) {
        ApiResponse<EmployeeDto> apiRes = registrationAPI.getEmployeeById(id).getBody();
        return apiRes.getData();
    }
}
