package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.controller.requestDto.AnalyzerTestResultDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.patientTestResult.PatientTestResultService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/analyzer-test")
@Slf4j
@RequiredArgsConstructor
public class AnalyzerTestController {

  private final ApiResponseEntityFactory apiResponseEntityFactory;
  private final PatientTestResultService patientTestResultService;

  @PostMapping("/result")
  public ResponseEntity<ApiResponse<Object>> result(
      @Valid @RequestBody AnalyzerTestResultDto analyzerTestResultDto) {
      return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(),
          patientTestResultService.saveAnalyzerTestResult(analyzerTestResultDto)
          );
  }

}
