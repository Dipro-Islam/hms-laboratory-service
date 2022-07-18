package co.egen.somch.lis.proxy.registration_service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.proxy.registration_service.dto.EmployeeSearchDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;


@Component
public class RegistrationAPIFallbackFactory implements FallbackFactory<RegistrationAPI> {

    @Autowired
    private ApiResponseEntityFactory responseFactory;

    @Override
    public RegistrationAPI create(Throwable cause) {
        return new RegistrationAPI() {

            @Override
            public ResponseEntity<ApiResponse<Page<EmployeeDto>>>
            getEmployeeList(@RequestBody EmployeeSearchDto employeeSearchDto) {
                return responseFactory.errorResponse("update employee attribute error");
            }

        };
    }

}

