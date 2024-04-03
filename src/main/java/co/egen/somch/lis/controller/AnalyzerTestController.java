package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.controller.requestDto.AnalyzerTestOrderDto;
import co.egen.somch.lis.controller.requestDto.AnalyzerTestResultDto;
import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.AnalyzerTestOrderProjection;
import co.egen.somch.lis.service.AnalyzerTestService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path = "/analyzer-test")
@Slf4j
@RequiredArgsConstructor
public class AnalyzerTestController {

  private final ApiResponseEntityFactory apiResponseEntityFactory;
  private final AnalyzerTestService analyzerTestService;

  @PostMapping("/order")
  public ResponseEntity<ApiResponse<List<AnalyzerTestOrderProjection>>> order(
      @Valid @RequestBody AnalyzerTestOrderDto analyzerTestOrderDto) {
    return apiResponseEntityFactory.getResponse(analyzerTestService.getAnalyzerTestOrder(analyzerTestOrderDto)
    );
  }

  @PostMapping("/result")
  public ResponseEntity<ApiResponse<Object>> result(
      @Valid @RequestBody AnalyzerTestResultDto analyzerTestResultDto) {
    PatientTestResultDto patientTestResultDto = analyzerTestService.saveAnalyzerTestResult(analyzerTestResultDto);
    if (ObjectUtils.isNotEmpty(patientTestResultDto)) {
      return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue());
    } else {
      return apiResponseEntityFactory.errorResponse(StatusEnum.DATA_IS_NOT_FOUND.getValue());
    }
  }

}
