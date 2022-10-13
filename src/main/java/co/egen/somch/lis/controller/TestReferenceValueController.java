package co.egen.somch.lis.controller;


import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.TestReferenceValueDto;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.testReferenceValue.TestReferenceValueService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(path="/test-reference-value")
@Slf4j
@RequiredArgsConstructor
public class TestReferenceValueController {

    private final ApiResponseEntityFactory apiResponseEntityFactory;

    private final TestReferenceValueService testReferenceValueService;

    @PostMapping()
    public ResponseEntity<ApiResponse<TestReferenceValueDto>> save(
            @Valid @RequestBody TestReferenceValueDto testReferenceValueDto) {
        log.info("Saving testReferenceValue", testReferenceValueDto);
        return apiResponseEntityFactory.saveResponse(
                StatusEnum.SAVE_SUCCESSFULLY.getValue(), testReferenceValueService.saveTestReferenceValue(testReferenceValueDto));
    }

    @PutMapping()
    public ResponseEntity<ApiResponse<TestReferenceValueDto>> update(@Valid @RequestBody TestReferenceValueDto testReferenceValueDto) {
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                testReferenceValueService.updateTestReferenceValue(testReferenceValueDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        testReferenceValueService.delete(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TestReferenceValueDto>> getById(@PathVariable("id") String id) {
        return apiResponseEntityFactory.getResponse(testReferenceValueService.getByTestReferenceValueId(id));
    }

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<Page<TestReferenceValueDto>>> searchTestReferenceValue(@RequestBody TestReferenceValueDto testReferenceValueDto) {
        return apiResponseEntityFactory.getResponse(testReferenceValueService.searchTestReferenceValue(testReferenceValueDto));
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<TestReferenceValueDto>>> findAllTestReferenceValue() {
        return apiResponseEntityFactory.getResponse(testReferenceValueService.findAllTestReferenceValue(true));
    }

    @GetMapping("/all-by-test-item_attribute-id/{testItemAttributeId}")
    public ResponseEntity<ApiResponse<List<TestReferenceValueDto>>> findAllByTestItemAttributeId(@PathVariable("testItemAttributeId") String testItemAttributeId) {
        return apiResponseEntityFactory.getResponse(testReferenceValueService.findAllByTestItemAttributeId(testItemAttributeId));
    }
}
