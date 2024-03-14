package co.egen.somch.lis.service.testSample;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.lis.dto.TestSampleSearchDto;
import co.egen.somch.lis.dto.TestSampleSetupDto;
import co.egen.somch.lis.entity.TestSample;
import co.egen.somch.lis.repository.TestSampleRepository;
import co.egen.somch.lis.service.predicate.TestSamplePredicate;
import co.egen.somch.lis.service.transform.TestSampleTransformSetupService;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@org.springframework.transaction.annotation.Transactional
@RequiredArgsConstructor
public class TestSampleService {

    private final TestSampleRepository testSampleRepository;

    public TestSampleSetupDto saveTestSampleSetup(TestSampleSetupDto testSampleSetupDto) {
        TestSample testSample = new TestSample();
        testSample = TestSampleTransformSetupService.toTestSample(testSample, testSampleSetupDto);
        testSample.setEnabled(testSampleSetupDto.getEnabled());
        return TestSampleTransformSetupService.toTestSampleDto(testSampleRepository.save(testSample), testSampleSetupDto);
    }

    public TestSampleSetupDto updateTestSampleSetup(TestSampleSetupDto testSampleSetupDto) {
        TestSample testSample = new TestSample();
        testSample = TestSampleTransformSetupService.toTestSample(testSample, testSampleSetupDto);
        testSample.setEnabled(testSampleSetupDto.getEnabled());
        return TestSampleTransformSetupService.toTestSampleDto(testSampleRepository.save(testSample), testSampleSetupDto);
    }

    public void deleteSaveTestSampleSetup(String id) {
        log.info("req for save test sample {}", id);
        testSampleRepository.deleteById(id);
    }

    public Page<TestSampleSetupDto> testSampleSetupDtoSearch(TestSampleSearchDto testSampleSearchDto, Pageable pageable) {
        Predicate predicate = TestSamplePredicate.searchTestSampleSetup(testSampleSearchDto);
        Pageable pageable1 = PageRequest.of(testSampleSearchDto.getPage(), testSampleSearchDto.getSize(), Sort.by("createdDate").descending());
        return TestSampleTransformSetupService.toTestSampleDtoPage(testSampleRepository.findAll(predicate, pageable1), pageable1);
    }

    public TestSampleSetupDto getTestSampleSetup(String id) {
        TestSampleSetupDto testSampleSetupDto = new TestSampleSetupDto();
        return TestSampleTransformSetupService.toTestSampleDto(testSampleRepository.findById(id).orElseThrow(() -> new UserInformException("Test Sample id: " + id)), testSampleSetupDto);
    }

    public List<TestSampleSetupDto> getAllSampleSetup() {
        List<TestSampleSetupDto> testSampleSetupDtos = new ArrayList<>();
        return TestSampleTransformSetupService.toTestSampleDtoList(testSampleRepository.findAll(), testSampleSetupDtos);
    }

    public List<TestSampleSetupDto> getAllSampleSetupByEnabled(Boolean enabled) {
        return TestSampleTransformSetupService.toTestSampleDtoList(testSampleRepository.findAllByEnabled(enabled), new ArrayList<>());
    }

    public boolean isAlreadyTestSampleExistByName(String name) {
        if(testSampleRepository.findBySampleName(name).isPresent()) {
            return true;
        }
        return false;
    }
}
