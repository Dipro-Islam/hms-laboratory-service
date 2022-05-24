package co.egen.somch.lis.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.AnalyzerService;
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
import java.util.Objects;

@RestController
@RequestMapping(path="/analyzer", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
@Tag(name = "AnalyzerController", description = "AnalyzerController description")
public class AnalyzerController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;
    private final AnalyzerService analyzerService;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerDto>> save(@Valid @RequestBody AnalyzerDto analyzerDto) {
        try {
            log.info("Saving analyzer", analyzerDto);
            return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), analyzerService.saveAnalyzer(analyzerDto));
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return apiResponseEntityFactory.notFound(e.getMessage());
        } catch (IllegalArgumentException e) {
            log.warn("{}", e.getMessage());
            return apiResponseEntityFactory.badRequest(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in Analyzer {}", e.getMessage());
            return apiResponseEntityFactory.errorResponse(StatusEnum.ERROR.getValue());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerDto>> update(@Valid @RequestBody AnalyzerDto analyzerDto) {
        try {
            return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                    analyzerService.updateAnalyzer(analyzerDto));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return apiResponseEntityFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in department {}", e.getMessage());
            return apiResponseEntityFactory.errorResponse(StatusEnum.ERROR.getValue());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        try {
            analyzerService.delete(id);
            return apiResponseEntityFactory.deleteResponse();
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return apiResponseEntityFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in analyzer delete {}", e.getMessage());
            return apiResponseEntityFactory.errorResponse(StatusEnum.ERROR.getValue());
        }
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<AnalyzerDto>> getById(@PathVariable("id") String id) {
        try {
            return apiResponseEntityFactory.getResponse(analyzerService.getByAnalyzerId(id));
        } catch (NotFoundException e) {
            log.error("{}", e.getMessage());
            return apiResponseEntityFactory.notFound(e.getMessage());
        } catch (Exception e) {
            log.error("Error in getting analyzer info by id {}", e.getMessage());
            return apiResponseEntityFactory.errorResponse(StatusEnum.ERROR.getValue());
        }
    }


}
