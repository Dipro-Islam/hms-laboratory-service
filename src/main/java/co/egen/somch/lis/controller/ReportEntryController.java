package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.ReportEntryDetailDto;
import co.egen.somch.lis.service.reportEntryService.ReportEntryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/report-entry", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class ReportEntryController {

    private final ApiResponseEntityFactory responseFactory;
    private final ReportEntryService reportEntryService;

    @GetMapping("/get-report_detail/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<ReportEntryDetailDto>> searchPatientTest(@PathVariable("id") String id) {
        try {

            return responseFactory.getResponse(reportEntryService.getPatientTest(id));
        } catch (Exception e) {
            log.error("Error in getting report details using detail id {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
