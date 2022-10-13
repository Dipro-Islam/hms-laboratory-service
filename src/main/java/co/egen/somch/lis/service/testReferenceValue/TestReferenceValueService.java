package co.egen.somch.lis.service.testReferenceValue;

import co.egen.somch.lis.dto.TestReferenceValueDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TestReferenceValueService {

    TestReferenceValueDto saveTestReferenceValue(TestReferenceValueDto testReferenceValueDto);
    TestReferenceValueDto updateTestReferenceValue(TestReferenceValueDto testReferenceValueDto);
    void delete(String id);
    TestReferenceValueDto getByTestReferenceValueId(String id);
    Page<TestReferenceValueDto> searchTestReferenceValue(TestReferenceValueDto testReferenceValueDto);
    List<TestReferenceValueDto> findAllTestReferenceValue(Boolean enabled);
    List<TestReferenceValueDto> findAllByTestItemAttributeId(String testItemAttributeId);
}
