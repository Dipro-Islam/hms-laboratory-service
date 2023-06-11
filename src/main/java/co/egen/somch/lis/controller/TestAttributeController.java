package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.TestItemAttributeDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.TestItemAttributeProjection;
import co.egen.somch.lis.service.testItemAttribute.TestItemAttributeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/test-item-attribute")
public class TestAttributeController {
    private final TestItemAttributeService testItemAttributeService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<TestItemAttributeDto>> saveTestItemAttribute(@RequestBody TestItemAttributeDto testItemAttributeDto) {
        log.info("req for save saveTestItemAttribute {}", testItemAttributeDto.toString());
        if (testItemAttributeService.isAlreadyTestItemAttributeExistByTestItemAttributeName(testItemAttributeDto.getAttributeName(), testItemAttributeDto.getTestItemId())) {
            return apiResponseEntityFactory.conflict("Item Attribute Name already exist in the test item!");
        } else {
            return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), testItemAttributeService.saveTestTestItemAttribute(testItemAttributeDto));
        }
    }

    @PutMapping()
    ResponseEntity<ApiResponse<TestItemAttributeDto>> updateTestItemAttribute(@RequestBody TestItemAttributeDto testItemAttributeDto) {
        log.info("req for update updateTestItemAttribute {}", testItemAttributeDto.toString());
        /*if (testItemAttributeService.isAlreadyTestItemAttributeExistByTestItemAttributeName(testItemAttributeDto.getAttributeName())) {
            return apiResponseEntityFactory.conflict("Item Attribute Name already exist!");
        } else {*/
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), testItemAttributeService.updateTestTestItemAttribute(testItemAttributeDto));
        /*}*/
    }

    @GetMapping()
    ResponseEntity<ApiResponse<TestItemAttributeProjection>> getTestItemAttribute(@RequestParam("id") String id) {
        log.info("req get item by getTestItemAttribute  {} : ", id);
        return apiResponseEntityFactory.getResponse(testItemAttributeService.getTestItemAttribute(id));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestItemAttributeProjection>>> getAllTestItemAttribute(@RequestBody GlobalTextSearchDto globalTextSearchDto, Pageable pageable) {
        log.info("req to get all getAllTestItemAttribute by pageable data");
        return apiResponseEntityFactory.getResponse(testItemAttributeService.getAllTestTestItemAttribute(globalTextSearchDto, pageable));
    }
    // ###use_pagination
    @GetMapping("/get-all")
    ResponseEntity<ApiResponse<List<TestItemAttributeProjection>>> getAllTestItemAttribute() {
        log.info("req to get all getAllTestItemAttribute by pageable data");
        return apiResponseEntityFactory.getResponse(testItemAttributeService.getAllTestTestItemAttribute());
    }
    // ###use_pagination
    @GetMapping("/get-all/by-test-item-id")
    ResponseEntity<ApiResponse<List<TestItemAttributeProjection>>> getAllTestItemAttributeByTestItemId(@RequestParam("id") String id) {
        log.info("req to get all getAllTestItemAttributeByTestItemId by {}", id);
        return apiResponseEntityFactory.getResponse(testItemAttributeService.getItemAttributeListByTestItemId(id));
    }

    @DeleteMapping()
    ResponseEntity<ApiResponse<Object>> deleteTestItemAttributeGroup(@RequestParam("id") String id) {
        log.info("req to delete deleteTestItemAttributeGroup id : {} : ", id);
        testItemAttributeService.deleteTestTestItemAttribute(id);
        return apiResponseEntityFactory.deleteResponse();
    }
    // ###use_pagination
    @PostMapping("/attribute-by-test-item-id")
    ResponseEntity<ApiResponse<List<TestItemAttributeDto>>> getAllTestItemAttribute(@RequestParam("testItemId") String testItemId) {
        return apiResponseEntityFactory.getResponse(testItemAttributeService.getTestItemAttributeByTestItemId(testItemId));
    }

}
