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
import org.springframework.web.bind.annotation.*;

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
        if (testItemAttributeGroupService.isAlreadyTestItemAttributeGroupExistByTestItemAttributeGroupName(testItemAttributeGroupDto.getAttributeGroupName())) {
            return apiResponseEntityFactory.conflict("Item Attribute Group Name already exist!");
        } else {
            return apiResponseEntityFactory.saveResponse(
                    StatusEnum.SAVE_SUCCESSFULLY.getValue(),
                    testItemAttributeGroupService.saveTestItemAttributeGroup(testItemAttributeGroupDto));
        }
    }

    @PutMapping()
    ResponseEntity<ApiResponse<TestItemAttributeGroupDto>> updateTestItemAttributeGroup(
      @RequestBody TestItemAttributeGroupDto testItemAttributeGroupDto) {
        log.info("req for save TestItemAttributeGroupDto {} : ", testItemAttributeGroupDto.toString());
        /*if (testItemAttributeGroupService.isAlreadyTestItemAttributeGroupExistByTestItemAttributeGroupName(testItemAttributeGroupDto.getAttributeGroupName())) {
            return apiResponseEntityFactory.conflict("Item Attribute Group Name already exist!");
        } else {*/
            return apiResponseEntityFactory.updateResponse(
                    StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                    testItemAttributeGroupService.updateTestItemAttributeGroup(testItemAttributeGroupDto));
        /*}*/
    }

    @GetMapping()
    ResponseEntity<ApiResponse<TestItemAttributeGroupDto>> getTestItemAttributeGroup(@RequestParam("id") String id) {
        log.info("req get item by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(testItemAttributeGroupService.getTestItemAttributeGroup(id));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestItemAttributeGroupDto>>> getAllTestItemAttributeGroup(
      @RequestBody GlobalTextSearchDto globalTextSearchDto) {
        log.info("req to get all TestItemAttributeGroupDto by pageable data");
        return apiResponseEntityFactory.getResponse(
          testItemAttributeGroupService.getTestItemAttributeGroupPage(globalTextSearchDto));
    }
    // ###use_pagination
    @GetMapping("/get-all")
    ResponseEntity<ApiResponse<List<TestItemAttributeGroupDto>>> getAllTestItemAttributeGroup() {
        log.info("req to get all TestItemAttributeGroupDto by pageable data");
        return apiResponseEntityFactory.getResponse(testItemAttributeGroupService.getAllTestItemAttributeGroup());
    }
    // ###use_pagination
    @GetMapping("/get-all-enabled")
    ResponseEntity<ApiResponse<List<TestItemAttributeGroupDto>>> getAllTestItemAttributeGroupByEnabled() {
        log.info("req to get all TestItemAttributeGroupDto by pageable data");
        return apiResponseEntityFactory.getResponse(testItemAttributeGroupService.getAllTestItemAttributeGroupByEnabled(true));
    }

    @DeleteMapping()
    ResponseEntity<ApiResponse<Object>> deleteTestItemAttributeGroup(@RequestParam("id") String id) {
        log.info("req to delete TestItemAttributeGroupDto id : {} : ", id);
        testItemAttributeGroupService.deleteTestItemAttributeGroup(id);
        return apiResponseEntityFactory.deleteResponse();
    }
}
