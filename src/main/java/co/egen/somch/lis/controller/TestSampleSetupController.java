package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.TestSampleSearchDto;
import co.egen.somch.lis.dto.TestSampleSetupDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.testSample.TestSampleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/test-sample-setup", produces = {"application/json"})
public class TestSampleSetupController {
    private final TestSampleService testSampleService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<TestSampleSetupDto>> saveTestSampleSetup(
      @RequestBody TestSampleSetupDto testSampleSetupDto) {
        log.info("req for save test sample {}", testSampleSetupDto.toString());
        return apiResponseEntityFactory.saveResponse(
          StatusEnum.SAVE_SUCCESSFULLY.getValue(), testSampleService.saveTestSampleSetup(testSampleSetupDto));
    }

    @PutMapping()
    ResponseEntity<ApiResponse<TestSampleSetupDto>> updateTestSampleSetup(
      @RequestBody TestSampleSetupDto testSampleSetupDto) {
        log.info("req for save test sample {} : ", testSampleSetupDto.toString());
        return apiResponseEntityFactory.updateResponse(
          StatusEnum.UPDATE_SUCCESSFULLY.getValue(), testSampleService.updateTestSampleSetup(testSampleSetupDto));
    }

    @GetMapping("/{id}")
    ResponseEntity<ApiResponse<TestSampleSetupDto>> getTestSampleSetup(@PathVariable String id) {
        log.info("req get sample by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(testSampleService.getTestSampleSetup(id));
    }

    @GetMapping("/all")
    ResponseEntity<ApiResponse<List<TestSampleSetupDto>>> getAllTestSampleSetup() {
        log.info("req get sample by id   : ");
        return apiResponseEntityFactory.getResponse(testSampleService.getAllSampleSetup());
    }

    @GetMapping("/all-enabled")
    ResponseEntity<ApiResponse<List<TestSampleSetupDto>>> getAllEnabledTestSampleSetup() {
        log.info("getAllEnabledTestSampleSetup");
        return apiResponseEntityFactory.getResponse(testSampleService.getAllSampleSetupByEnabled(true));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestSampleSetupDto>>> getAllTestSampleSetup(
      @RequestBody TestSampleSearchDto testSampleSearchDto, Pageable pageable) {
        log.info("req to get all testSample by pageable data");
        return apiResponseEntityFactory.getResponse(
          testSampleService.testSampleSetupDtoSearch(testSampleSearchDto, pageable));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<ApiResponse<Object>> deleteTestSampleSetup(@PathVariable String id) {
        log.info("req to delete id : {} : ", id);
        testSampleService.deleteSaveTestSampleSetup(id);
        return apiResponseEntityFactory.deleteResponse();
    }
}
