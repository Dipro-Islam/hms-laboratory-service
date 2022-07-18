package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.dto.PatientTestResultEntrySaveDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.patientTestResult.PatientTestResultService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
}
