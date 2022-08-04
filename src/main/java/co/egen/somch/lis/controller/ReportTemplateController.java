package co.egen.somch.lis.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.controller.requestDto.ReportTemplateSearchDto;
import co.egen.somch.lis.controller.responseDto.DepartmentDto;
import co.egen.somch.lis.controller.responseDto.ReportTemplateDto;
import co.egen.somch.lis.controller.responseDto.TestAttributeDto;
import co.egen.somch.lis.controller.responseDto.TestDto;
import co.egen.somch.lis.dto.ReportTemplateDetailDto;
import co.egen.somch.lis.service.reportTemplate.ReportTemplateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/report-template", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class ReportTemplateController {

    private final ApiResponseEntityFactory responseFactory;
    private final ReportTemplateService reportTemplateService;

    @GetMapping("/get-test-department")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<DepartmentDto>>> getTestDepartmentList() {
        try {
            return responseFactory.getResponse(reportTemplateService.getDepartmentList());
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting test department {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/get-test/{departmentId}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<TestDto>>> getTestList(@PathVariable("departmentId") String departmentId) {
        try {
            return responseFactory.getResponse(reportTemplateService.getTestList(departmentId));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting test list by department id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/get-test-attribute/{testId}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<TestAttributeDto>>> getTestAttributeList(@PathVariable("testId") String testId) {
        try {
            return responseFactory.getResponse(reportTemplateService.getTestAttributeList(testId));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting test attribute list by test id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/save")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> saveReportTemplate(@RequestBody ReportTemplateDetailDto request) {
        try {
            if (reportTemplateService.saveReportTemplate(request)) {
                return responseFactory.saveResponse("Report Template has been saved successfully");
            } else {
                return responseFactory.errorResponse("Duplicate Report Template Name has found");
            }
        } catch (Exception e) {
            log.error("Error in saving Report Template {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PostMapping("/get")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<ReportTemplateDto>>> getReportTemplateList(@RequestBody ReportTemplateSearchDto search) {
        try {
            return responseFactory.getResponse(reportTemplateService.getReportTemplateList(search));

        } catch (Exception e) {
            log.error("Error in getting all report template search {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @GetMapping("/get/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<ReportTemplateDetailDto>> getReportTemplate(@PathVariable("id") String id) {
        try {
            return responseFactory.getResponse(reportTemplateService.getReportTemplate(id));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting report template {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

}
