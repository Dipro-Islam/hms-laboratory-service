package co.egen.somch.lis.controller;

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
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/test-item-setup", produces = {"application/json"})
public class TestItemSetupController {
    private final TestItemSetupService testItemSetupService;
    private final ApiResponseEntityFactory apiResponseEntityFactory;
    private final ApiResponseEntityFactory responseFactory;

    @PostMapping()
    ResponseEntity<ApiResponse<TestItemDto>> saveTestItemSetup(@RequestBody TestItemDto testItemDto) {
        log.info("req for save test item {}", testItemDto.toString());
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), testItemSetupService.saveTestItemSetup(testItemDto));
    }

    @PostMapping("/search-for-billing")
    ResponseEntity<ApiResponse<List<TestDetailForBillingDto>>> testDetailForBilling(@RequestBody TestDetailSearchDto testDetailSearchDto) {
        log.info("req for testDetailForBilling {}", testDetailSearchDto.toString());
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), testItemSetupService.testDetailListForBilling(testDetailSearchDto));
    }

    @PostMapping("/get-all-by-ids-for-billing")
    ResponseEntity<ApiResponse<List<TestDetailForBillingDto>>> testDetailForBilling(@Valid @RequestBody TestDetailBillingRequestDto testDetailBillingRequestDto) {
        log.info("req for TestDetailForBillingDto {}", testDetailBillingRequestDto);
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), testItemSetupService.testDetailListForBilling(testDetailBillingRequestDto));
    }

    @PutMapping()
    ResponseEntity<ApiResponse<TestItemDto>> updateTestItemSetup(@RequestBody TestItemDto testItemDto) {
        log.info("req for save test item {} : ", testItemDto.toString());
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(), testItemSetupService.updateTestItemSetup(testItemDto));
    }

    @GetMapping("/{id}")
    ResponseEntity<ApiResponse<TestItemProjection>> getTestItemSetup(@PathVariable String id) {
        log.info("req get item by id  {} : ", id);
        return apiResponseEntityFactory.getResponse(testItemSetupService.getTestItemSetup(id));
    }

    @PostMapping("/search")
    ResponseEntity<ApiResponse<Page<TestItemProjection>>> getAllTestItemSetup(@RequestBody TestItemSearchDto testItemSearchDto, Pageable pageable) {
        log.info("req to get all item by pageable data");
        return apiResponseEntityFactory.getResponse(testItemSetupService.getAllTestItemSetup(testItemSearchDto, pageable));
    }

    @PostMapping("/search/by-name")
    ResponseEntity<ApiResponse<Page<TestItemProjection>>> getAllTestItemSetupByName(@RequestBody TestItemSearchDto testItemSearchDto, Pageable pageable) {
        log.info("req to get all item by name and pageable data");
        return apiResponseEntityFactory.getResponse(testItemSetupService.getAllTestItemSetupByName(testItemSearchDto, pageable));
    }

    @GetMapping("/get-all")
    ResponseEntity<ApiResponse<List<TestItemProjection>>> getAllTestItemSetup() {
        log.info("req to get all item by pageable data");
        return apiResponseEntityFactory.getResponse(testItemSetupService.getAllTestItemSetup());
    }

    @PostMapping("/search/all-enabled")
    ResponseEntity<ApiResponse<Page<TestItemDto>>> searchAllEnabledTestItem(@RequestBody TestItemSearchDto testItemSearchDto, Pageable pageable) {
        log.info("req to search all enabled item by pageable data");
        return apiResponseEntityFactory.getResponse(testItemSetupService.getAllTestItemByEnabled(testItemSearchDto, pageable));
    }

    @DeleteMapping("/{id}")
    ResponseEntity<ApiResponse<Object>> deleteTestItemSetup(@PathVariable String id) {
        log.info("req to delete item id : {} : ", id);
        testItemSetupService.deleteTestItemSetup(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @PostMapping("/search-test-item-for-prescription")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<TestDetailForPrescriptionDto>>> testDetailForPrescription(@Valid @RequestBody TestDetailSearchDto search) {
        return responseFactory.getResponse(testItemSetupService.testDetailForPrescription(search));
    }

    @PostMapping("/search-by-prescription")
    ResponseEntity<ApiResponse<List<TestDetailForPrescriptionDto>>> testDetailByPrescription(@RequestBody TestDetailSearchDto testDetailSearchDto) {
        log.info("req for testDetailByPrescription {}", testDetailSearchDto.toString());
        return apiResponseEntityFactory.getResponse(testItemSetupService.testDetailByPrescription(testDetailSearchDto));
    }

}
