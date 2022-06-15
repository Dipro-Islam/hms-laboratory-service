package co.egen.somch.lis.service.testItemAttributeGroup;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.TestItemAttributeGroupDto;
import co.egen.somch.lis.entity.TestItemAttributeGroup;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.repository.TestItemAttributeGroupRepository;
import co.egen.somch.lis.service.predicate.TestAttributeGroupPredicateService;
import co.egen.somch.lis.service.transform.TestItemAttributeGroupTransformService;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class TestItemAttributeGroupServiceImpl implements TestItemAttributeGroupService {
    private final TestItemAttributeGroupRepository testItemAttributeGroupRepository;

    @Override
    public TestItemAttributeGroupDto saveTestItemAttributeGroup(TestItemAttributeGroupDto testItemAttributeGroupDto) {
        TestItemAttributeGroup testItemAttributeGroup = TestItemAttributeGroupTransformService.toTestItemAttributeGroup(new TestItemAttributeGroup(), testItemAttributeGroupDto);
        testItemAttributeGroup.setEnabled(testItemAttributeGroupDto.getEnabled());
        return TestItemAttributeGroupTransformService.toTestItemAttributeGroupDto(testItemAttributeGroupRepository.save(testItemAttributeGroup), new TestItemAttributeGroupDto());
    }

    @Override
    public TestItemAttributeGroupDto updateTestItemAttributeGroup(TestItemAttributeGroupDto testItemAttributeGroupDto) {
        TestItemAttributeGroup testItemAttributeGroup = TestItemAttributeGroupTransformService.toTestItemAttributeGroup(new TestItemAttributeGroup(), testItemAttributeGroupDto);
        testItemAttributeGroup.setEnabled(testItemAttributeGroupDto.getEnabled());
        return TestItemAttributeGroupTransformService.toTestItemAttributeGroupDto(testItemAttributeGroupRepository.save(testItemAttributeGroup), new TestItemAttributeGroupDto());
    }

    @Override
    public void deleteTestItemAttributeGroup(String id) {
        testItemAttributeGroupRepository.deleteById(id);
    }

    @Override
    public TestItemAttributeGroupDto getTestItemAttributeGroup(String id) {
        return TestItemAttributeGroupTransformService.toTestItemAttributeGroupDto(testItemAttributeGroupRepository.findById(id).orElseThrow(() -> new NotFoundException("Test Sample", "id", id)), new TestItemAttributeGroupDto());
    }

    @Override
    public List<TestItemAttributeGroupDto> getAllTestItemAttributeGroup() {
        List<TestItemAttributeGroupDto> testItemAttributeGroupDtoList = new ArrayList<>();
        return TestItemAttributeGroupTransformService.toTestAttributeGroupDtoList(testItemAttributeGroupRepository.findAll(), testItemAttributeGroupDtoList);
    }

    @Override
    public Page<TestItemAttributeGroupDto> getTestItemAttributeGroupPage(GlobalTextSearchDto globalTextSearchDto, Pageable pageable) {
        log.info("getTestItemAttributeGroupPage");
        Predicate predicate = TestAttributeGroupPredicateService.searchTestItemAttributeGroup(globalTextSearchDto);
        return TestItemAttributeGroupTransformService.toTestSampleDtoPage(testItemAttributeGroupRepository.findAll(predicate, pageable), pageable);

    }


}
