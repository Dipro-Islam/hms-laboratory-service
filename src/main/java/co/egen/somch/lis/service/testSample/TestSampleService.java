package co.egen.somch.lis.service.testSample;

import co.egen.somch.lis.dto.TestSampleDto;
import co.egen.somch.lis.dto.TestSampleSearchDto;
import co.egen.somch.lis.entity.TestSample;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.repository.TestSampleRepository;
import co.egen.somch.lis.service.predicate.TestSamplePredicateService;
import co.egen.somch.lis.service.transform.TestSampleTransformService;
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

    public TestSampleDto saveTestSample(TestSampleDto testSampleDto) {
        TestSample testSample = new TestSample();
        testSample = TestSampleTransformService.toTestSample(testSample, testSampleDto);
        return TestSampleTransformService.toTestSampleDto(testSampleRepository.save(testSample), testSampleDto);
    }

    public TestSampleDto updateTestSample(TestSampleDto testSampleDto) {
        TestSample testSample = new TestSample();
        testSample = TestSampleTransformService.toTestSample(testSample, testSampleDto);
        return TestSampleTransformService.toTestSampleDto(testSampleRepository.save(testSample), testSampleDto);
    }

    public void deleteSaveTestSample(String id) {
        log.info("req for save test sample {}", id);
        testSampleRepository.deleteById(id);
    }

    public Page<TestSampleDto> getAllTestSample(TestSampleSearchDto testSampleSearchDto, Pageable pageable) {
        Predicate predicate = TestSamplePredicateService.searchTestSample(testSampleSearchDto);
        return TestSampleTransformService.toTestSampleDtoPage(testSampleRepository.findAll(predicate, pageable), pageable);
    }

    public TestSampleDto getTestSample(String id) {
        TestSampleDto testSampleDto = new TestSampleDto();
        return TestSampleTransformService.toTestSampleDto(testSampleRepository.findById(id).orElseThrow(() -> new NotFoundException("Test Sample", "id", id)), testSampleDto);
    }
}
