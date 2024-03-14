package co.egen.somch.lis.service.testSampleContainerSetup;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.lis.dto.TestSampleContainerDto;
import co.egen.somch.lis.dto.TestSampleContainerSearchDto;
import co.egen.somch.lis.entity.TestSampleContainer;
import co.egen.somch.lis.repository.TestSampleContainerSetupRepository;
import co.egen.somch.lis.service.predicate.TestSampleContainerPredicate;
import co.egen.somch.lis.service.transform.TestSampleContainerSetupTransformService;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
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
@AllArgsConstructor
@org.springframework.transaction.annotation.Transactional
public class TestSampleContainerSetupServiceImpl implements TestSampleContainerSetupService {

    private final TestSampleContainerSetupRepository testSampleContainerSetupRepository;

    @Override
    public TestSampleContainerDto saveTestSampleContainerSetup(TestSampleContainerDto testSampleContainerDto) {
        log.info("saveTestSampleContainerSetup");
        TestSampleContainer testSampleContainer = new TestSampleContainer();
        testSampleContainer = TestSampleContainerSetupTransformService.toTestSampleContainer(testSampleContainer, testSampleContainerDto);
        testSampleContainer.setEnabled(testSampleContainerDto.getEnabled());
        return TestSampleContainerSetupTransformService.totoTestSampleContainerDto(testSampleContainerSetupRepository.save(testSampleContainer), testSampleContainerDto);
    }

    @Override
    public TestSampleContainerDto updateTestSampleContainerSetup(TestSampleContainerDto testSampleContainerDto) {
        log.info("updateTestSampleContainerSetup");
        TestSampleContainer testSampleContainer = new TestSampleContainer();
        testSampleContainer = TestSampleContainerSetupTransformService.toTestSampleContainer(testSampleContainer, testSampleContainerDto);
        testSampleContainer.setEnabled(testSampleContainerDto.getEnabled());
        return TestSampleContainerSetupTransformService.totoTestSampleContainerDto(testSampleContainerSetupRepository.save(testSampleContainer), testSampleContainerDto);
    }

    @Override
    public void deleteTestSampleContainerSetup(String id) {
        log.info("deleteTestSampleContainerSetup");
        testSampleContainerSetupRepository.deleteById(id);
    }

    @Override
    public Page<TestSampleContainerDto> searchTestContainerSetup(TestSampleContainerSearchDto testSampleContainerSearchDto, Pageable pageable) {
      log.info("getAllTestSampleContainerSetup");
      Predicate predicate = TestSampleContainerPredicate.searchTestSampleContainerSetup(testSampleContainerSearchDto);
      Pageable pageable1 = PageRequest.of(testSampleContainerSearchDto.getPage(), testSampleContainerSearchDto.getSize(),
        Sort.by("createdDate").descending());
      return TestSampleContainerSetupTransformService.toTestSampleContainerPage(testSampleContainerSetupRepository.findAll(predicate, pageable1), pageable1);
    }

    @Override
    public List<TestSampleContainerDto> getAllTestSampleContainer() {
        log.info("getAllTestSampleContainerSetup");
        List<TestSampleContainerDto> testSampleContainerDtoList = new ArrayList<>();
        return TestSampleContainerSetupTransformService.toTestSampleContainerDtoList(testSampleContainerSetupRepository.findAll(), testSampleContainerDtoList);
    }

    @Override
    public boolean isAlreadyTestSampleContainerExistByName(String containerName) {
        if(testSampleContainerSetupRepository.findBySampleContainerName(containerName).isPresent()) {
            return true;
        }
        return false;
    }

    @Override
    public TestSampleContainerDto getTestSampleContainerContainerSetup(String id) {
        log.info("getTestSampleContainerContainerSetup");
        TestSampleContainerDto TestSampleContainerDto = new TestSampleContainerDto();
        return TestSampleContainerSetupTransformService.totoTestSampleContainerDto(testSampleContainerSetupRepository.findById(id).orElseThrow(() -> new UserInformException("Test Sample id: " + id)), TestSampleContainerDto);
    }

}
