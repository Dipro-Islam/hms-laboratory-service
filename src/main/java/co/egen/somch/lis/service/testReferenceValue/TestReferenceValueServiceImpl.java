package co.egen.somch.lis.service.testReferenceValue;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.lis.dto.TestReferenceValueDto;
import co.egen.somch.lis.entity.TestReferenceValue;
import co.egen.somch.lis.repository.TestReferenceValueRepository;
import co.egen.somch.lis.service.predicate.TestReferenceValuePredicate;
import co.egen.somch.lis.service.transform.TestReferenceValueTransformService;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
@org.springframework.transaction.annotation.Transactional
public class TestReferenceValueServiceImpl implements TestReferenceValueService{

    private final TestReferenceValueRepository testReferenceValueRepository;

    @Override
    public TestReferenceValueDto saveTestReferenceValue(TestReferenceValueDto testReferenceValueDto) {
        TestReferenceValue testReferenceValue = testReferenceValueRepository.save(TestReferenceValueTransformService.toTestReferenceValue(new TestReferenceValue(), testReferenceValueDto));
        return TestReferenceValueTransformService.toTestReferenceValueDto(new TestReferenceValueDto(), testReferenceValue);
    }

    @Override
    public TestReferenceValueDto updateTestReferenceValue(TestReferenceValueDto testReferenceValueDto) {
        return null;
    }

    @Override
    public void delete(String id) {
        testReferenceValueRepository.deleteById(id);
    }

    @Override
    public TestReferenceValueDto getByTestReferenceValueId(String id) {
        if(StringUtils.isBlank(id)) {
            throw new IllegalArgumentException(String.format("testReferenceValueId cannot be empty [%s]",id));
        }
        Optional<TestReferenceValue> testReferenceValueOptional = testReferenceValueRepository.findById(id);
        if(testReferenceValueOptional.isEmpty()) {
            throw new UserInformException(String.format("TestReferenceValue is not found with id [%s]", id));
        }
        return TestReferenceValueTransformService.toTestReferenceValueDto(new TestReferenceValueDto(), testReferenceValueOptional.get());
    }

    @Override
    public Page<TestReferenceValueDto> searchTestReferenceValue(TestReferenceValueDto testReferenceValueDto) {
        if(testReferenceValueDto == null) {
            throw new IllegalArgumentException("testReferenceValueDto cannot be empty!");
        }
        Pageable pageable = PageRequest.of(testReferenceValueDto.getPage(), testReferenceValueDto.getSize(), Sort.by("createdDate").descending());
        Predicate testReferenceValuePredicate = TestReferenceValuePredicate.searchTestReferenceValue(testReferenceValueDto);
        return TestReferenceValueTransformService.toTestReferenceValueDtoPage(testReferenceValueRepository.findAll(testReferenceValuePredicate, pageable), pageable);
    }

    @Override
    public List<TestReferenceValueDto> findAllTestReferenceValue(Boolean enabled) {
        return TestReferenceValueTransformService.toTestReferenceValueDtoList(testReferenceValueRepository.findAllByEnabled(enabled), new ArrayList<>());
    }

    @Override
    public List<TestReferenceValueDto> findAllByTestItemAttributeId(String testItemAttributeId) {
        return TestReferenceValueTransformService.toTestReferenceValueDtoList(testReferenceValueRepository.findAllByTestItemAttributeId(testItemAttributeId), new ArrayList<>());
    }
}
