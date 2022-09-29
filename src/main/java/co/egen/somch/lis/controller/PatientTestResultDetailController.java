package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.PatientTestResultEntrySaveDto;
import co.egen.somch.lis.dto.PatientTestResultUpdateStatusDto;
import co.egen.somch.lis.dto.ReportStatusUpdateDto;
import co.egen.somch.lis.dto.ResultEntryFetchDto;
import co.egen.somch.lis.dto.projection.PatientTestResultEntryProjection;
import co.egen.somch.lis.service.patientTestResult.PatientTestResultService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/patient-test-result-detail", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
@Tag(name = "PatientTestResultController", description = "PatientTestDetailController description")
public class PatientTestResultDetailController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;

    private final PatientTestResultService patientTestResultService;

    @PostMapping("/get-reports")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<PatientTestResultEntryProjection>>> getPatientTestResultDetail(@RequestBody ResultEntryFetchDto resultEntryFetchDto) {
        return apiResponseEntityFactory.getResponse(patientTestResultService.getAllPatientTestResultDetail(resultEntryFetchDto));
    }

    @PostMapping("/get-reports/microbiology")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<PatientTestResultEntryProjection>>> getAllPatientTestResultDetailMicrobiology(@RequestBody ResultEntryFetchDto resultEntryFetchDto) {
        return apiResponseEntityFactory.getResponse(patientTestResultService.getAllPatientTestResultDetailMicrobiology(resultEntryFetchDto));
    }

    @PostMapping("/update-test-status")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getPatientTestResultDetail(@RequestBody PatientTestResultUpdateStatusDto patientTestResultUpdateStatusDto) {
        patientTestResultService.patientTestDetailStatusUpdate(patientTestResultUpdateStatusDto);
        return apiResponseEntityFactory.getResponse(HttpStatus.OK);
    }

    @PostMapping("/update-report-status")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<?> getPatientTestResultDetail(@RequestBody ReportStatusUpdateDto reportStatusUpdateDto) {
        return apiResponseEntityFactory.updateResponse(patientTestResultService.reportStatusUpdateByReportUUID(reportStatusUpdateDto));
    }

    @PostMapping("/save-entry")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<PatientTestResultEntryProjection>>> saveResultEntry(@RequestBody PatientTestResultEntrySaveDto patientTestResultEntrySaveDto) {
        return null;
    }

}
