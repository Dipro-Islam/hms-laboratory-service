package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.patientTest.PatientTestService;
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

@RestController
@RequestMapping(path = "/patient-test", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
@Tag(name = "PatientTestController", description = "PatientTestController description")
public class PatientTestController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;

    private final PatientTestService patientTestService;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestDto>> save(@Valid @RequestBody PatientTestDto patientTestDto) {
        log.info("Saving patientTest", patientTestDto);
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), patientTestService.save(patientTestDto));
    }

    @PutMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestDto>> update(@Valid @RequestBody PatientTestDto patientTestDto) {
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                patientTestService.update(patientTestDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        patientTestService.delete(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestDto>> getById(@PathVariable("id") String id) {
        return apiResponseEntityFactory.getResponse(patientTestService.getById(id));
    }

    @GetMapping("by-test-detail-id/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestDto>> getByTestDetailId(@PathVariable("id") String id) {
        return apiResponseEntityFactory.getResponse(patientTestService.getByTestDetailId(id));
    }

    @PostMapping("/search-patient-test")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestDto>> searchPatientTest(@RequestBody PatientTestDto patientTestDto) {
        return apiResponseEntityFactory.getResponse(patientTestService.searchPatientTest(patientTestDto));
    }
}
