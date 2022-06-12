package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.analyzerAttribute.AnalyzerAttributeService;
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
import java.util.List;

@RestController
@RequestMapping(path="/analyzer-attribute", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
@Tag(name = "AnalyzerAttributeController", description = "AnalyzerAttributeController description")
public class AnalyzerAttributeController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;
    private final AnalyzerAttributeService analyzerAttributeService;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerAttributeDto>> save(@Valid @RequestBody AnalyzerAttributeDto analyzerAttributeDto) {
        log.info("Saving analyzer attribute", analyzerAttributeDto);
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), analyzerAttributeService.saveAnalyzerAttribute(analyzerAttributeDto));
    }

    @PutMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerAttributeDto>> update(@Valid @RequestBody AnalyzerAttributeDto analyzerAttributeDto) {
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                analyzerAttributeService.updateAnalyzerAttribute(analyzerAttributeDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        analyzerAttributeService.delete(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerAttributeDto>> getById(@PathVariable("id") String id) {
        return apiResponseEntityFactory.getResponse(analyzerAttributeService.getByAnalyzerAttributeId(id));
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<AnalyzerAttributeDto>>> searchAnalyzerAttribute(@RequestBody AnalyzerAttributeDto analyzerAttributeDto) {
        return apiResponseEntityFactory.getResponse(analyzerAttributeService.searchAnalyzerAttribute(analyzerAttributeDto));
    }

    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<AnalyzerAttributeDto>>> findAllAnalyzerAttribute() {
        return apiResponseEntityFactory.getResponse(analyzerAttributeService.findAllAnalyzerAttribute(true));
    }
}
