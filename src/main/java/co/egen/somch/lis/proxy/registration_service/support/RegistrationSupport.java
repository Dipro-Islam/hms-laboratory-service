package co.egen.somch.lis.proxy.registration_service.support;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.proxy.registration_service.RegistrationAPI;
import co.egen.somch.lis.proxy.registration_service.dto.EmployeeSearchDto;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RegistrationSupport {

    private final RegistrationAPI registrationAPI;


    public ResponseEntity<ApiResponse<Page<EmployeeDto>>> getEmployeeList(EmployeeSearchDto employeeSearchDto) {
        return this.registrationAPI.getEmployeeList(employeeSearchDto);
    }

}
