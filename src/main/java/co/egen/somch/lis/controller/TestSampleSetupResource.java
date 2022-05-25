package co.egen.somch.lis.controller;

import co.egen.somch.lis.dto.TestSampleSearchDto;
import co.egen.somch.lis.dto.TestSampleSetupDto;
import co.egen.somch.lis.service.testSample.TestSampleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/test-sample-setup", produces = {"application/json"})
public class TestSampleSetupResource {
    private final TestSampleService testSampleService;

    @PostMapping()
    TestSampleSetupDto saveTestSampleSetup(@RequestBody TestSampleSetupDto testSampleSetupDto) {
        log.info("req for save test sample {}", testSampleSetupDto.toString());
        return testSampleService.saveTestSampleSetup(testSampleSetupDto);
    }

    @PutMapping()
    TestSampleSetupDto updateTestSampleSetup(@RequestBody TestSampleSetupDto testSampleSetupDto) {
        log.info("req for save test sample {}", testSampleSetupDto.toString());
        return testSampleService.updateTestSampleSetup(testSampleSetupDto);
    }

    @GetMapping("/{id}")
    TestSampleSetupDto getTestSampleSetup(@PathVariable String id) {
        log.info("req get sample by id  {}", id);
        return testSampleService.getTestSampleSetup(id);
    }

    @GetMapping("/get-all2")
    Page<TestSampleSetupDto> getAllTestSampleSetup() {
        log.info("req 222");
        return null;
    }

    @GetMapping("/get-all")
    Page<TestSampleSetupDto> getAllTestSampleSetup(@RequestBody TestSampleSearchDto testSampleSearchDto, Pageable pageable) {
        log.info("req to get all testSample by pageable data");
        return testSampleService.getAllTestSampleSetup(testSampleSearchDto, pageable);
    }

    @DeleteMapping("/{id}")
    void deleteTestSampleSetup(@PathVariable String id) {
        log.info("req to get all testSample by pageable data");
        testSampleService.deleteSaveTestSampleSetup(id);
    }
}
