package co.egen.somch.lis.proxy.registrationService;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.controller.requestDto.EmployeeSearchDto;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class RegistrationAPIFallbackFactory implements FallbackFactory<RegistrationAPI> {

    private final ApiResponseEntityFactory responseFactory;

    @Override
    public RegistrationAPI create(Throwable cause) {
        return new RegistrationAPI() {
            @Override
            public ResponseEntity<ApiResponse<EmployeeDto>> getEmployeeById(String id) {
                return responseFactory.errorResponse("Employee of registration-service ERROR");
            }

            @Override
            public ResponseEntity<ApiResponse<EmployeeDto>> getEmployee(String id) {
                return responseFactory.errorResponse("Registration Employee-service Error");
            }

            @Override
            public ResponseEntity<ApiResponse<Page<EmployeeDto>>> getAllEmployee(EmployeeSearchDto employeeSearchDto) {
                return responseFactory.errorResponse("Registration Employee List by department-service Error");
            }
        };
    }
}

