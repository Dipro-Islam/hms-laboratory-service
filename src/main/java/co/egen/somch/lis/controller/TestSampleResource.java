package co.egen.somch.lis.controller;

import co.egen.somch.lis.dto.TestSampleDto;
import co.egen.somch.lis.dto.TestSampleSearchDto;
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
@RequestMapping(path = "/test-sample", produces = {"application/json"})
public class TestSampleResource {
    private final TestSampleService testSampleService;

    @PostMapping("/save")
    TestSampleDto saveTestSample(TestSampleDto testSampleDto) {
        log.info("req for save test sample {}", testSampleDto.toString());
        return testSampleService.saveTestSample(testSampleDto);
    }

    @PutMapping("/update")
    TestSampleDto updateTestSample(TestSampleDto testSampleDto) {
        log.info("req for save test sample {}", testSampleDto.toString());
        return testSampleService.updateTestSample(testSampleDto);
    }

    @GetMapping("/get/{id}")
    TestSampleDto getTestSample(@PathVariable String id) {
        log.info("req get sample by id  {}", id);
        return testSampleService.getTestSample(id);
    }

    @GetMapping("/get-all")
    Page<TestSampleDto> getAllTestSample(@RequestBody TestSampleSearchDto testSampleSearchDto, Pageable pageable) {
        log.info("req to get all testSample by pageable data");
        return testSampleService.getAllTestSample(testSampleSearchDto, pageable);
    }

    @DeleteMapping("/delete/{id}")
    void deleteTestSample(@PathVariable String id) {
        log.info("req to get all testSample by pageable data");
        testSampleService.deleteSaveTestSample(id);
    }
}
