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
@RequestMapping(path = "/test-template-setup")
public class TestTemplateSetupController {
    private final TestTemplateSetupService testTemplateSetupService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<TestTemplateDto>> saveTestTemplateSetup(@RequestBody TestTemplateDto testTemplateDto) {
        log.info("req for save test template {}", testTemplateDto.toString());
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(),
          testTemplateSetupService.saveTestTemplateSetup(testTemplateDto));
    }

    @PutMapping()
    ResponseEntity<ApiResponse<TestTemplateDto>> updateTestTemplateSetup(@RequestBody TestTemplateDto testTemplateDto) {
        log.info("req for save test template {} : ", testTemplateDto.toString());
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
          testTemplateSetupService.updateTestTemplateSetup(testTemplateDto));
    }

    @GetMapping("/{id}")
    ResponseEntity<ApiResponse<TestTemplateDto>> getTestTemplateSetup(@PathVariable String id) {
        log.info("req get template by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(testTemplateSetupService.getTestTemplateSetup(id));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestTemplateDto>>> searchTestTemplateSetup(
      @RequestBody TestTemplateSearchDto testTemplateSearchDto, Pageable pageable) {
        log.info("req to get all TestTemplate by pageable data");
        return apiResponseEntityFactory.getResponse(
          testTemplateSetupService.searchAllTestTemplateSetup(testTemplateSearchDto, pageable));
    }

    @GetMapping("/get-all")
    ResponseEntity<ApiResponse<List<TestTemplateDto>>> getAllTestTemplateSetup() {
        log.info("req to get all TestTemplate by pageable data");
        return apiResponseEntityFactory.getResponse(testTemplateSetupService.getAllTestTemplateSetup());
    }

    @GetMapping("/get-all-parent")
    ResponseEntity<ApiResponse<List<TestTemplateDto>>> getAllParentTestTemplateSetup() {
        log.info("req to get all getAllParentTestTemplateSetup by pageable data");
        return apiResponseEntityFactory.getResponse(testTemplateSetupService.getAllParentTestTemplateSetup());
    }

    @GetMapping("/get-all-enabled")
    ResponseEntity<ApiResponse<List<TestTemplateDto>>> getAllEnabledParentTestTemplate() {
        log.info("getAllEnabledParentTestTemplate");
        return apiResponseEntityFactory.getResponse(testTemplateSetupService.getAllParentTestTemplateByEnabled());
    }

    @DeleteMapping("/{id}")
    ResponseEntity<ApiResponse<Object>> deleteTestTemplateSetup(@PathVariable String id) {
        log.info("req to delete id : {} : ", id);
        testTemplateSetupService.deleteTestTemplateSetup(id);
        return apiResponseEntityFactory.deleteResponse();
    }
}
