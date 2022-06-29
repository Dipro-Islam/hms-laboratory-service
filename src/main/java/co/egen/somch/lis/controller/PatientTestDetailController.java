package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.PatientDetailsSearchDto;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailProjection;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.ResultEntryProjection;
import co.egen.somch.lis.service.patientTestDetail.PatientTestDetailService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
@RequestMapping(path = "/patient-test-detail", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
@Tag(name = "PatientTestDetailController", description = "PatientTestDetailController description")
public class PatientTestDetailController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;

    private final PatientTestDetailService patientTestDetailService;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestDetailDto>> save(@Valid @RequestBody PatientTestDetailDto patientTestDetailDto) {
        log.info("Saving patientTest", patientTestDetailDto);
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), patientTestDetailService.save(patientTestDetailDto));
    }

    @PutMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<PatientTestDetailDto>> update(@Valid @RequestBody PatientTestDetailDto patientTestDetailDto) {
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                patientTestDetailService.update(patientTestDetailDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        patientTestDetailService.delete(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admōin')")
    public ResponseEntity<ApiResponse<PatientTestDetailDto>> getById(@PathVariable("id") String id) {
        return apiResponseEntityFactory.getResponse(patientTestDetailService.getById(id));
    }

    @PostMapping("/search-patient-test-detail")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<PatientTestDetailProjection>>> searchPatientTest(@RequestBody PatientTestDetailDto patientTestDetailDto) {
        return apiResponseEntityFactory.getResponse(patientTestDetailService.searchPatientTestDetailPage(patientTestDetailDto));
    }

    @PostMapping("/list-search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<ResultEntryProjection>>> patientDetailsList(@RequestBody PatientDetailsSearchDto patientDetailsSearchDto, Pageable pageable) {
        return apiResponseEntityFactory.getResponse(patientTestDetailService.patientDetailsList(patientDetailsSearchDto, pageable));
    }
}
