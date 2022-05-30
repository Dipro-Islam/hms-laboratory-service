package co.egen.somch.lis.service.testSampleContainerSetup;

import co.egen.somch.lis.dto.TestSampleContainerDto;
import co.egen.somch.lis.dto.TestSampleContainerSearchDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TestSampleContainerSetupService {
    TestSampleContainerDto saveTestSampleContainerSetup(TestSampleContainerDto testSampleContainerDto);

    TestSampleContainerDto updateTestSampleContainerSetup(TestSampleContainerDto testSampleContainerDto);

    void deleteTestSampleContainerSetup(String id);

    Page<TestSampleContainerDto> getAllTestSampleContainerSetup(TestSampleContainerSearchDto testSampleContainerSearchDto, Pageable pageable);

    TestSampleContainerDto getTestSampleContainerContainerSetup(String id);
}
