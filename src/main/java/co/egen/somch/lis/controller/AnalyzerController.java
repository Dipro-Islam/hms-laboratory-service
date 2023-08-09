package co.egen.somch.lis.controller;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.analyzer.AnalyzerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/analyzer")
@Slf4j
@RequiredArgsConstructor
public class AnalyzerController {

  private final ApiResponseEntityFactory apiResponseEntityFactory;
  private final AnalyzerService analyzerService;

  @PostMapping()
  public ResponseEntity<ApiResponse<AnalyzerDto>> save(@Valid @RequestBody AnalyzerDto analyzerDto) {
    analyzerService.saveAnalyzer(analyzerDto);
    return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue());
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<AnalyzerDto>> update(@Valid @RequestBody AnalyzerDto analyzerDto) {
    analyzerService.updateAnalyzer(analyzerDto);
    return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue());
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    try {
      analyzerService.delete(id);
      return apiResponseEntityFactory.deleteResponse();
    } catch (Exception e) {
      if (e.getMessage().contains("ConstraintViolationException")) {
        throw new UserInformException("This Analyzer has reference value");
      } else {
        throw new UserInformException("Error in deleting Analyzer");
      }
    }
  }

  @GetMapping()
  public ResponseEntity<ApiResponse<AnalyzerDto>> getById(@RequestParam("id") String id) {
    return apiResponseEntityFactory.getResponse(analyzerService.getByAnalyzerId(id));
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<AnalyzerDto>>> searchAnalyzer(@RequestBody AnalyzerDto analyzerDto) {
    return apiResponseEntityFactory.getResponse(analyzerService.searchAnalyzer(analyzerDto));
  }

  // ###use_pagination
  @GetMapping("/all")
  public ResponseEntity<ApiResponse<List<AnalyzerDto>>> findAllAnalyzer() {
    return apiResponseEntityFactory.getResponse(analyzerService.findAllAnalyzer(true));
  }

}
