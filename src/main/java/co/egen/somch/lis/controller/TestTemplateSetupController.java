package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.TestTemplateDto;
import co.egen.somch.lis.dto.TestTemplateSearchDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.testTemplateSetup.TestTemplateSetupService;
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
@RequestMapping(path = "/test-template-setup")
public class TestTemplateSetupController {
    private final TestTemplateSetupService testTemplateSetupService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<TestTemplateDto>> saveTestTemplateSetup(@RequestBody TestTemplateDto testTemplateDto) {
        log.info("req for save test template {}", testTemplateDto.toString());
        if (testTemplateSetupService.isAlreadyTestTemplateExistByName(testTemplateDto.getTemplateName())) {
            return apiResponseEntityFactory.conflict("Test Template Name already exist!");
        } else {
            return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(),
                    testTemplateSetupService.saveTestTemplateSetup(testTemplateDto));
        }
    }

    @PutMapping()
    ResponseEntity<ApiResponse<TestTemplateDto>> updateTestTemplateSetup(@RequestBody TestTemplateDto testTemplateDto) {
        log.info("req for save test template {} : ", testTemplateDto.toString());
        /*if (testTemplateSetupService.isAlreadyTestTemplateExistByName(testTemplateDto.getTemplateName())) {
            return apiResponseEntityFactory.conflict("Test Template Name already exist!");
        } else {*/
            return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                    testTemplateSetupService.updateTestTemplateSetup(testTemplateDto));

    }

    @GetMapping()
    ResponseEntity<ApiResponse<TestTemplateDto>> getTestTemplateSetup(@RequestParam("id") String id) {
        log.info("req get template by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(testTemplateSetupService.getTestTemplateSetup(id));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestTemplateDto>>> searchTestTemplateSetup(
      @RequestBody TestTemplateSearchDto testTemplateSearchDto) {
        log.info("req to get all TestTemplate by pageable data");
        return apiResponseEntityFactory.getResponse(
          testTemplateSetupService.searchAllTestTemplateSetup(testTemplateSearchDto));
    }
    // ###use_pagination
    @GetMapping("/get-all")
    ResponseEntity<ApiResponse<List<TestTemplateDto>>> getAllTestTemplateSetup() {
        log.info("req to get all TestTemplate by pageable data");
        return apiResponseEntityFactory.getResponse(testTemplateSetupService.getAllTestTemplateSetup());
    }
    // ###use_pagination
    @GetMapping("/get-all-parent")
    ResponseEntity<ApiResponse<List<TestTemplateDto>>> getAllParentTestTemplateSetup() {
        log.info("req to get all getAllParentTestTemplateSetup by pageable data");
        return apiResponseEntityFactory.getResponse(testTemplateSetupService.getAllParentTestTemplateSetup());
    }
    // ###use_pagination
    @GetMapping("/get-all-enabled")
    ResponseEntity<ApiResponse<List<TestTemplateDto>>> getAllEnabledParentTestTemplate() {
        log.info("getAllEnabledParentTestTemplate");
        return apiResponseEntityFactory.getResponse(testTemplateSetupService.getAllParentTestTemplateByEnabled());
    }

    @DeleteMapping()
    ResponseEntity<ApiResponse<Object>> deleteTestTemplateSetup(@RequestParam("id") String id) {
        log.info("req to delete id : {} : ", id);
        testTemplateSetupService.deleteTestTemplateSetup(id);
        return apiResponseEntityFactory.deleteResponse();
    }
}
