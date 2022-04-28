package co.egen.somch.lis.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.AnalyzerSetupDto;
import co.egen.somch.lis.service.DepartmentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/department", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
@Tag(name ="DepartmentController", description="DepartmentController description")
public class DepartmentController {
    
    private final ApiResponseEntityFactory responseFactory;
    private final DepartmentService departmentService;
    
    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerSetupDto>> save(@Valid @RequestBody AnalyzerSetupDto analyzerSetupDto) {
        try {
            return responseFactory.saveResponse(
                "department save success",
                departmentService.saveDepartment(analyzerSetupDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    
}
