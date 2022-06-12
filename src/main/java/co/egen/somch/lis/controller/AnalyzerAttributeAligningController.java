package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import co.egen.somch.lis.dto.projection.AnalyzerAttributeAligningProjection;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.analyzerAttributeAligning.AnalyzerAttributeAligningService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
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
@Slf4j
@RequiredArgsConstructor
@RequestMapping(path = "/analyzer-attribute-aligning", produces = {"application/json"})
@Tag(name = "AnalyzerAttributeAligningController", description = "AnalyzerAttributeAligningController description")
public class AnalyzerAttributeAligningController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;
    private final AnalyzerAttributeAligningService analyzerAttributeAligningService;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerAttributeAligningDto>> save(@Valid @RequestBody AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        log.info("Saving analyzer attribute aligning", analyzerAttributeAligningDto);
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), analyzerAttributeAligningService.saveAnalyzerAttributeAligning(analyzerAttributeAligningDto));
    }

    @PutMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerAttributeAligningDto>> update(@Valid @RequestBody AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                analyzerAttributeAligningService.updateAnalyzerAttributeAligning(analyzerAttributeAligningDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        analyzerAttributeAligningService.delete(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerAttributeAligningDto>> getById(@PathVariable("id") String id) {
        return apiResponseEntityFactory.getResponse(analyzerAttributeAligningService.getByAnalyzerAttributeAligningId(id));
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<AnalyzerAttributeAligningProjection>>> searchAnalyzerAttributeAligning(@RequestBody AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        return apiResponseEntityFactory.getResponse(analyzerAttributeAligningService.searchAnalyzerAttributeAligning(analyzerAttributeAligningDto));
    }
}
