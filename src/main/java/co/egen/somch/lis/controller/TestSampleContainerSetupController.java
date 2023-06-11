package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.TestSampleContainerDto;
import co.egen.somch.lis.dto.TestSampleContainerSearchDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.testSampleContainerSetup.TestSampleContainerSetupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/test-sample-container-setup", produces = {"application/json"})
public class TestSampleContainerSetupController {
    private final TestSampleContainerSetupService testSampleContainerSetupService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<TestSampleContainerDto>> saveTestSampleContainerSetup(
      @RequestBody TestSampleContainerDto testSampleContainerDto) {
        log.info("rest call saveTestSampleContainerSetup {}", testSampleContainerDto.toString());
        if (testSampleContainerSetupService.isAlreadyTestSampleContainerExistByName(testSampleContainerDto.getSampleContainerName())) {
            return apiResponseEntityFactory.conflict("Sample Container Name already exist!");
        } else {
            return apiResponseEntityFactory.saveResponse(
                    StatusEnum.SAVE_SUCCESSFULLY.getValue(),
                    testSampleContainerSetupService.saveTestSampleContainerSetup(testSampleContainerDto));
        }
    }

    @PutMapping()
    ResponseEntity<ApiResponse<TestSampleContainerDto>> updateTestSampleContainerSetup(
      @RequestBody TestSampleContainerDto testSampleContainerDto) {
        log.info("rest call updateTestSampleContainerSetup {}", testSampleContainerDto.toString());
        /*if (testSampleContainerSetupService.isAlreadyTestSampleContainerExistByName(testSampleContainerDto.getSampleContainerName())) {
            return apiResponseEntityFactory.conflict("Sample Container Name already exist!");
        } else {*/
            return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                    testSampleContainerSetupService.updateTestSampleContainerSetup(testSampleContainerDto));

    }

    @GetMapping()
    ResponseEntity<ApiResponse<TestSampleContainerDto>> getTestSampleSContaineretup(@RequestParam("id") String id) {
        log.info("rest call getTestSampleSetup {}", id);
        return apiResponseEntityFactory.getResponse(
          testSampleContainerSetupService.getTestSampleContainerContainerSetup(id));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestSampleContainerDto>>> findAllTestSampleContainerDto(
      @RequestBody TestSampleContainerSearchDto testSampleContainerSearchDto, Pageable pageable) {
        log.info("rest call to search test sample container dto   {}", testSampleContainerSearchDto.toString());
        return apiResponseEntityFactory.getResponse(
          testSampleContainerSetupService.searchTestContainerSetup(testSampleContainerSearchDto, pageable));
    }
    // ###use_pagination
    @GetMapping("/get-all")
    ResponseEntity<ApiResponse<List<TestSampleContainerDto>>> getAllTestSampleContainerDto() {
        log.info("rest call getAllTestSampleSetup ");
        return apiResponseEntityFactory.getResponse(testSampleContainerSetupService.getAllTestSampleContainer());
    }

    @DeleteMapping()
    ResponseEntity<ApiResponse<Object>> deleteTestSampleContainerSetup(@RequestParam("id") String id) {
        log.info("rest call deleteTestSampleSetup {}", id.toString());
        testSampleContainerSetupService.deleteTestSampleContainerSetup(id);
        return apiResponseEntityFactory.deleteResponse();
    }
}
