package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.controller.requestDto.ReportEntryDto;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.ReportEntryDetailDto;
import co.egen.somch.lis.service.reportEntryService.ReportEntryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/report-entry")
@Slf4j
@RequiredArgsConstructor
public class ReportEntryController {

    private final ApiResponseEntityFactory responseFactory;
    private final ReportEntryService reportEntryService;

    @GetMapping("/get-report-detail")
    public ResponseEntity<ApiResponse<ReportEntryDetailDto>> getPatientDetail(@RequestParam("id") String id) {
        try {

            return responseFactory.getResponse(reportEntryService.getPatientTest(id));
        } catch (Exception e) {
            log.error("Error in getting report details using detail id {}", id);
            return responseFactory.errorResponse("Error");
        }
    }

    @PutMapping("/save-report-detail")
    public ResponseEntity<ApiResponse<ReportEntryDetailDto>> saveReportDetail(@RequestBody ReportEntryDto request) {
        try {
            return responseFactory.getResponse(reportEntryService.saveTestReport(request));

        } catch (Exception e) {
            log.error("Error in saving Test Result {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }

    @PutMapping("/save-patient-test-detail")
    public ResponseEntity<ApiResponse<PatientTestDetailDto>> resultEntryOnPatientTestDetail(@RequestBody PatientTestDetailDto patientTestDetailDto) {
        try {
            return responseFactory.getResponse(reportEntryService.resultEntryOnPatientTestDetail(patientTestDetailDto));

        } catch (Exception e) {
            log.error("Error in saving Test Result {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
}
