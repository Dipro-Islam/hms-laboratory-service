package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.dto.PatientTestResultEntrySaveDto;
import co.egen.somch.lis.dto.PatientTestResultPreviewReportDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.request_dto.PathologyReportRequestDto;
import co.egen.somch.lis.request_dto.PathologyReportRequestPatientTestDetailIdDto;
import co.egen.somch.lis.service.patientTestResult.PatientTestResultService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/patient-test-result", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
@Tag(name = "PatientTestResultController", description = "PatientTestDetailController description")
public class PatientTestResultController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;

    private final PatientTestResultService patientTestResultService;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestResultDto>> save(@Valid @RequestBody PatientTestResultDto patientTestResultDto) {
        log.info("Saving patientTest", patientTestResultDto);
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), patientTestResultService.savePatientTestResult(patientTestResultDto));
    }

    @PutMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestResultDto>> update(@Valid @RequestBody PatientTestResultDto patientTestResultDto) {
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                patientTestResultService.updatePatientTestResult(patientTestResultDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestResultDto>> delete(@PathVariable("id") String id) {
        patientTestResultService.deletePatientTestResult(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestResultDto>> getById(@PathVariable("id") String id) {
        return apiResponseEntityFactory.getResponse(patientTestResultService.getPatientTestResult(id));
    }

    @GetMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<PatientTestResultDto>>> getAll() {
        return apiResponseEntityFactory.getResponse(patientTestResultService.getAllPatientTestResultDetail());
    }

    @PostMapping("/result-entry")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Boolean>> resultEntrySave(@RequestBody PatientTestResultEntrySaveDto patientTestResultEntrySaveDto) {
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), patientTestResultService.savePatientTestEntry(patientTestResultEntrySaveDto));
    }

    @PostMapping("/result-entry-addendum")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Boolean>> resultEntryAddendum(@RequestBody PatientTestResultEntrySaveDto patientTestResultEntrySaveDto) {
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), patientTestResultService.resultEntryAddendum(patientTestResultEntrySaveDto));
    }

    @PreAuthorize("hasAnyRole('system-admin')")
    @PostMapping("/generate-pathology-hematology-report")
    public ResponseEntity<?> generateLaboratoryHematologyReport(@Valid @RequestBody PathologyReportRequestDto pathologyReportRequestDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(patientTestResultService.generateLaboratoryHematologyReport(pathologyReportRequestDto));
        } catch (Exception ex) {
            log.error("Error in pathology hematology report {}", ex.getMessage());
            return apiResponseEntityFactory.errorResponse("Error");
        }
    }

    @PreAuthorize("hasAnyRole('system-admin')")
    @PostMapping("/generate-pathology-hematology-report-preview")
    public ResponseEntity<ApiResponse<PatientTestResultPreviewReportDto>> generateLaboratoryHematologyReportPreview(@Valid @RequestBody PathologyReportRequestDto pathologyReportRequestDto) {
        try {
            return apiResponseEntityFactory.getResponse(patientTestResultService.generateLaboratoryHematologyPreviewReport(pathologyReportRequestDto));
        } catch (Exception ex) {
            log.error("Error in pathology hematology report preview {}", ex.getMessage());
            return apiResponseEntityFactory.errorResponse("Error");
        }
    }

    @PreAuthorize("hasAnyRole('system-admin')")
    @PostMapping("/generate-pathology-hematology-report-by-patient-test-detail-id")
    public ResponseEntity<?> generateLaboratoryHematologyReportByPatientTestDetailId(@RequestBody PathologyReportRequestPatientTestDetailIdDto pathologyReportRequestPatientTestDetailIdDto) {
        try {
            String fileName = UUID.randomUUID().toString().concat(".pdf");
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("filename", fileName);
            return ResponseEntity.status(HttpStatus.OK).headers(headers)
                    .body(patientTestResultService.generateLaboratoryHematologyReport(patientTestResultService.getPathologyReportRequestByPatientTestDetailId(pathologyReportRequestPatientTestDetailIdDto.getPatientTestDetailId())));
        } catch (Exception ex) {
            log.error("Error in pathology hematology report {}", ex.getMessage());
            return apiResponseEntityFactory.errorResponse("Error");
        }
    }
}
