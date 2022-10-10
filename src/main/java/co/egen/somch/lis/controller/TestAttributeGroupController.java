package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.TestItemAttributeGroupDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.testItemAttributeGroup.TestItemAttributeGroupService;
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
@RequestMapping(path = "/test-item-attribute-group")
public class TestAttributeGroupController {
    private final TestItemAttributeGroupService testItemAttributeGroupService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<TestItemAttributeGroupDto>> saveTestItemAttributeGroup(
      @RequestBody TestItemAttributeGroupDto testItemAttributeGroupDto) {
        log.info("req for save TestItemAttributeGroupDto {}", testItemAttributeGroupDto.toString());
        return apiResponseEntityFactory.saveResponse(
          StatusEnum.SAVE_SUCCESSFULLY.getValue(),
          testItemAttributeGroupService.saveTestItemAttributeGroup(testItemAttributeGroupDto));
    }

    @PutMapping()
    ResponseEntity<ApiResponse<TestItemAttributeGroupDto>> updateTestItemAttributeGroup(
      @RequestBody TestItemAttributeGroupDto testItemAttributeGroupDto) {
        log.info("req for save TestItemAttributeGroupDto {} : ", testItemAttributeGroupDto.toString());
        return apiResponseEntityFactory.updateResponse(
          StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
          testItemAttributeGroupService.updateTestItemAttributeGroup(testItemAttributeGroupDto));
    }

    @GetMapping("/{id}")
    ResponseEntity<ApiResponse<TestItemAttributeGroupDto>> getTestItemAttributeGroup(@PathVariable String id) {
        log.info("req get item by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(testItemAttributeGroupService.getTestItemAttributeGroup(id));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestItemAttributeGroupDto>>> getAllTestItemAttributeGroup(
      @RequestBody GlobalTextSearchDto globalTextSearchDto, Pageable pageable) {
        log.info("req to get all TestItemAttributeGroupDto by pageable data");
        return apiResponseEntityFactory.getResponse(
          testItemAttributeGroupService.getTestItemAttributeGroupPage(globalTextSearchDto, pageable));
    }

    @GetMapping("/get-all")
    ResponseEntity<ApiResponse<List<TestItemAttributeGroupDto>>> getAllTestItemAttributeGroup() {
        log.info("req to get all TestItemAttributeGroupDto by pageable data");
        return apiResponseEntityFactory.getResponse(testItemAttributeGroupService.getAllTestItemAttributeGroup());
    }

    @GetMapping("/get-all-enabled")
    ResponseEntity<ApiResponse<List<TestItemAttributeGroupDto>>> getAllTestItemAttributeGroupByEnabled() {
        log.info("req to get all TestItemAttributeGroupDto by pageable data");
        return apiResponseEntityFactory.getResponse(testItemAttributeGroupService.getAllTestItemAttributeGroupByEnabled(true));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<ApiResponse<Object>> deleteTestItemAttributeGroup(@PathVariable String id) {
        log.info("req to delete TestItemAttributeGroupDto id : {} : ", id);
        testItemAttributeGroupService.deleteTestItemAttributeGroup(id);
        return apiResponseEntityFactory.deleteResponse();
    }
}
