package co.egen.somch.lis.service.testSample;

import co.egen.somch.lis.dto.TestSampleSearchDto;
import co.egen.somch.lis.dto.TestSampleSetupDto;
import co.egen.somch.lis.entity.TestSampleSetup;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.repository.TestSampleRepository;
import co.egen.somch.lis.service.predicate.TestSamplePredicateService;
import co.egen.somch.lis.service.transform.TestSampleTransformSetupService;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TestSampleService {

    private final TestSampleRepository testSampleRepository;

    public TestSampleSetupDto saveTestSampleSetup(TestSampleSetupDto testSampleSetupDto) {
        TestSampleSetup testSampleSetup = new TestSampleSetup();
        testSampleSetup = TestSampleTransformSetupService.toTestSample(testSampleSetup, testSampleSetupDto);
        return TestSampleTransformSetupService.toTestSampleDto(testSampleRepository.save(testSampleSetup), testSampleSetupDto);
    }

    public TestSampleSetupDto updateTestSampleSetup(TestSampleSetupDto testSampleSetupDto) {
        TestSampleSetup testSampleSetup = new TestSampleSetup();
        testSampleSetup = TestSampleTransformSetupService.toTestSample(testSampleSetup, testSampleSetupDto);
        return TestSampleTransformSetupService.toTestSampleDto(testSampleRepository.save(testSampleSetup), testSampleSetupDto);
    }

    public void deleteSaveTestSampleSetup(String id) {
        log.info("req for save test sample {}", id);
        testSampleRepository.deleteById(id);
    }

    public Page<TestSampleSetupDto> getAllTestSampleSetup(TestSampleSearchDto testSampleSearchDto, Pageable pageable) {
        Predicate predicate = TestSamplePredicateService.searchTestSampleSetup(testSampleSearchDto);
        return TestSampleTransformSetupService.toTestSampleDtoPage(testSampleRepository.findAll(predicate, pageable), pageable);
    }

    public TestSampleSetupDto getTestSampleSetup(String id) {
        TestSampleSetupDto testSampleSetupDto = new TestSampleSetupDto();
        return TestSampleTransformSetupService.toTestSampleDto(testSampleRepository.findById(id).orElseThrow(() -> new NotFoundException("Test Sample", "id", id)), testSampleSetupDto);
    }
}
