package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.AnalyzerAttributeProjection;
import co.egen.somch.lis.service.analyzerAttribute.AnalyzerAttributeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/analyzer-attribute", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class AnalyzerAttributeController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;
    private final AnalyzerAttributeService analyzerAttributeService;

    @PostMapping()
    public ResponseEntity<ApiResponse<AnalyzerAttributeDto>> save(@Valid @RequestBody AnalyzerAttributeDto analyzerAttributeDto) {
        log.info("Saving analyzer attribute", analyzerAttributeDto);
        if(analyzerAttributeService.isAlreadyAnalyzerAttributeExistByAnalyzerName(analyzerAttributeDto.getAnalyzerAttributeName())) {
            return apiResponseEntityFactory.conflict("Analyzer Attribute Name already exist!");
        } else {
            return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), analyzerAttributeService.saveAnalyzerAttribute(analyzerAttributeDto));
        }
    }

    @PutMapping()
    public ResponseEntity<ApiResponse<AnalyzerAttributeDto>> update(@Valid @RequestBody AnalyzerAttributeDto analyzerAttributeDto) {
        log.info("Saving analyzer attribute", analyzerAttributeDto);
        if(analyzerAttributeService.isAlreadyAnalyzerAttributeExistByAnalyzerName(analyzerAttributeDto.getAnalyzerAttributeName())) {
            return apiResponseEntityFactory.conflict("Analyzer Attribute Name already exist!");
        } else {
            return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                    analyzerAttributeService.updateAnalyzerAttribute(analyzerAttributeDto));
        }
    }

    @DeleteMapping()
    public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
        analyzerAttributeService.delete(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<AnalyzerAttributeDto>> getById(@RequestParam("id") String id) {
        return apiResponseEntityFactory.getResponse(analyzerAttributeService.getByAnalyzerAttributeId(id));
    }

    @GetMapping("/find-by-analyzer")
    public ResponseEntity<ApiResponse<List<AnalyzerAttributeProjection>>> findListByAnalyzerId(@RequestParam("id") String id) {
        return apiResponseEntityFactory.getResponse(analyzerAttributeService.findListByAnalyzerId(id));
    }

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<Page<AnalyzerAttributeDto>>> searchAnalyzerAttribute(
            @RequestBody AnalyzerAttributeDto analyzerAttributeDto) {
        return apiResponseEntityFactory.getResponse(
                analyzerAttributeService.searchAnalyzerAttribute(analyzerAttributeDto));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<AnalyzerAttributeDto>>> findAllAnalyzerAttribute() {
        return apiResponseEntityFactory.getResponse(analyzerAttributeService.findAllAnalyzerAttribute(true));
    }
}
