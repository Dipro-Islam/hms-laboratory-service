package co.egen.somch.lis.proxy.registration_service;

/*@FeignClient(name = "registration-service", fallbackFactory = RegistrationAPIFallbackFactory.class,
        configuration = ProxyConfiguration.class)*/
public interface RegistrationAPI {

    /*@PutMapping("/api/v1/registration/employee/search")
    ResponseEntity<ApiResponse<Page<EmployeeDto>>> getEmployeeList(@RequestBody EmployeeSearchDto employeeSearchDto);
*/

}
