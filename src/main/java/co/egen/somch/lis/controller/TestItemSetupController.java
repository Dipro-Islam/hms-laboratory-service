package co.egen.somch.lis.controller;

import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.*;
import co.egen.somch.lis.dto.TestItemDtoForPrescription;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.testItem.TestItemSetupService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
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
        if(testItemSetupService.isAlreadyItemExistByItemName(testItemDto.getName())) {
            return apiResponseEntityFactory.conflict("Item name already exist!");
        } else if (testItemSetupService.isAlreadyItemExistByItemCode(testItemDto.getCode())) {
            return apiResponseEntityFactory.conflict("Item code already exist!");
        } else if (testItemSetupService.isAlreadyItemExistByItemNameAndItemCode(testItemDto.getName(), testItemDto.getCode())) {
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

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestItemDto>>> searchTestItem(@RequestBody TestItemSearchDto testItemSearchDto) {
        log.info("req to get all item by pageable data");
        return apiResponseEntityFactory.getResponse(testItemSetupService.searchTestItem(testItemSearchDto));
    }

    @PostMapping("/search-test-item-for-prescription")
    public ResponseEntity<ApiResponse<List<TestItemDtoForPrescription>>> testDetailForPrescription(
      @Valid @RequestBody TestDetailSearchDto search) {
        return responseFactory.getResponse(testItemSetupService.testDetailForPrescription(search));
    }

}
