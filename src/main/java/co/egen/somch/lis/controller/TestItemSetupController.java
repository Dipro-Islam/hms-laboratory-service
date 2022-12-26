package co.egen.somch.lis.controller;

import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.TestDetailBillingRequestDto;
import co.egen.somch.lis.dto.TestDetailForBillingDto;
import co.egen.somch.lis.dto.TestDetailForPrescriptionDto;
import co.egen.somch.lis.dto.TestDetailSearchDto;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemSearchDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.projection.TestItemProjection;
import co.egen.somch.lis.service.testItem.TestItemSetupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/test-item-setup")
public class TestItemSetupController extends BadRequestHandler {

    private final TestItemSetupService testItemSetupService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;
    private final ApiResponseEntityFactory responseFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<TestItemDto>> saveTestItemSetup(@RequestBody TestItemDto testItemDto) {
        log.info("req for save test item {}", testItemDto.toString());
        if(testItemSetupService.isAlreadyItemExistByItemName(testItemDto.getItemName())) {
            return apiResponseEntityFactory.conflict("Item name already exist!");
        } else if (testItemSetupService.isAlreadyItemExistByItemCode(testItemDto.getTestItemCode())) {
            return apiResponseEntityFactory.conflict("Item code already exist!");
        } else if (testItemSetupService.isAlreadyItemExistByItemNameAndItemCode(testItemDto.getItemName(), testItemDto.getTestItemCode())) {
            return apiResponseEntityFactory.conflict("Item Name and code already exist!");
        } else {
            return apiResponseEntityFactory.saveResponse(
                    StatusEnum.SAVE_SUCCESSFULLY.getValue(), testItemSetupService.saveTestItemSetup(testItemDto));
        }
    }

    @PostMapping("/search-for-billing")
    ResponseEntity<ApiResponse<List<TestDetailForBillingDto>>> testDetailForBilling(
      @RequestBody TestDetailSearchDto testDetailSearchDto) {
        log.info("req for testDetailForBilling {}", testDetailSearchDto.toString());
        return apiResponseEntityFactory.getResponse(
          testItemSetupService.testDetailListForBilling(testDetailSearchDto));
    }

    @PostMapping("/get-all-by-ids-for-billing")
    ResponseEntity<ApiResponse<List<TestDetailForBillingDto>>> testDetailForBilling(
      @Valid @RequestBody TestDetailBillingRequestDto testDetailBillingRequestDto) {
        log.info("req for TestDetailForBillingDto {}", testDetailBillingRequestDto);
        return apiResponseEntityFactory.getResponse(
          testItemSetupService.testDetailListForBilling(testDetailBillingRequestDto));
    }

    @PutMapping()
    ResponseEntity<ApiResponse<TestItemDto>> updateTestItemSetup(@RequestBody TestItemDto testItemDto) {
        log.info("req for save test item {} : ", testItemDto.toString());
        /*if(testItemSetupService.isAlreadyItemExistByItemNameAndItemCode(testItemDto.getItemName(), testItemDto.getTestItemCode())) {
            return apiResponseEntityFactory.conflict("Item name and code already exist!");
        } else if (testItemSetupService.isAlreadyItemExistByItemCode(testItemDto.getTestItemCode())) {
            return apiResponseEntityFactory.conflict("Item code already exist!");
        } else {*/
            return apiResponseEntityFactory.updateResponse(
                    StatusEnum.UPDATE_SUCCESSFULLY.getValue(), testItemSetupService.updateTestItemSetup(testItemDto));
        /*}*/
    }

    @GetMapping()
    ResponseEntity<ApiResponse<TestItemProjection>> getTestItemSetup(@RequestParam("id") String id) {
        log.info("req get item by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(testItemSetupService.getTestItemSetup(id));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestItemProjection>>> getAllTestItemSetup(
      @RequestBody TestItemSearchDto testItemSearchDto, Pageable pageable) {
        log.info("req to get all item by pageable data");
        return apiResponseEntityFactory.getResponse(testItemSetupService.getAllTestItemSetup(testItemSearchDto, pageable));
    }

    @PostMapping("/search/by-name")
    ResponseEntity<ApiResponse<Page<TestItemProjection>>> getAllTestItemSetupByName(
      @RequestBody TestItemSearchDto testItemSearchDto, Pageable pageable) {
        log.info("req to get all item by name and pageable data");
        return apiResponseEntityFactory.getResponse(
          testItemSetupService.getAllTestItemSetupByName(testItemSearchDto, pageable));
    }

    @GetMapping("/get-all")
    ResponseEntity<ApiResponse<List<TestItemProjection>>> getAllTestItemSetup() {
        log.info("req to get all item by pageable data");
        return apiResponseEntityFactory.getResponse(testItemSetupService.getAllTestItemSetup());
    }

    @PostMapping("/search/all-enabled")
    ResponseEntity<ApiResponse<Page<TestItemDto>>> searchAllEnabledTestItem(
      @RequestBody TestItemSearchDto testItemSearchDto, Pageable pageable) {
        log.info("req to search all enabled item by pageable data");
        return apiResponseEntityFactory.getResponse(
          testItemSetupService.getAllTestItemByEnabled(testItemSearchDto, pageable));
    }

    @DeleteMapping()
    ResponseEntity<ApiResponse<Object>> deleteTestItemSetup(@RequestParam("id") String id) {
        log.info("req to delete item id : {} : ", id);
        testItemSetupService.deleteTestItemSetup(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @PostMapping("/search-test-item-for-prescription")
    public ResponseEntity<ApiResponse<List<TestDetailForPrescriptionDto>>> testDetailForPrescription(
      @Valid @RequestBody TestDetailSearchDto search) {
        return responseFactory.getResponse(testItemSetupService.testDetailForPrescription(search));
    }

    @PostMapping("/search-by-prescription")
    ResponseEntity<ApiResponse<List<TestDetailForPrescriptionDto>>> testDetailByPrescription(
      @RequestBody TestDetailSearchDto testDetailSearchDto) {
        log.info("req for testDetailByPrescription {}", testDetailSearchDto.toString());
        return apiResponseEntityFactory.getResponse(testItemSetupService.testDetailByPrescription(testDetailSearchDto));
    }

}
