package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.EmployeeDto;
import co.egen.somch.lis.dto.EmployeePrivilegeSearchDto;
import co.egen.somch.lis.service.lisEmployeePrivilege.LisEmployeePrivilegeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/employee-privilege", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
@Tag(name = "LisEmployeePrivilegeController", description = "LisEmployeePrivilegeController description")
public class LisEmployeePrivilegeController {
    private final ApiResponseEntityFactory apiResponseEntityFactory;
    private final LisEmployeePrivilegeService lisEmployeePrivilegeService;

    @PostMapping("/get-by-privilege")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<EmployeeDto>>> getEmployeeListByPrivilege(@RequestBody EmployeePrivilegeSearchDto employeePrivilegeSearchDto) {
        log.info("Getting Employee By Privilege", employeePrivilegeSearchDto);
        return apiResponseEntityFactory.getResponse(lisEmployeePrivilegeService.getEmployeeListByPrivilege(employeePrivilegeSearchDto));
    }


}
