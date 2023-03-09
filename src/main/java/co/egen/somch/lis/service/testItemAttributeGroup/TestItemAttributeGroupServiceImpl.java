package co.egen.somch.lis.service.testItemAttributeGroup;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.TestItemAttributeGroupDto;
import co.egen.somch.lis.entity.QTestItemAttributeGroup;
import co.egen.somch.lis.entity.TestItemAttributeGroup;
import co.egen.somch.lis.repository.TestItemAttributeGroupRepository;
import co.egen.somch.lis.repository.TestItemAttributeRepository;
import co.egen.somch.lis.service.predicate.TestAttributeGroupPredicate;
import co.egen.somch.lis.service.transform.TestItemAttributeGroupTransformService;
import com.google.common.collect.Lists;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class TestItemAttributeGroupServiceImpl implements TestItemAttributeGroupService {
    private final TestItemAttributeRepository testItemAttributeRepository;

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
        return TestItemAttributeGroupTransformService.toTestItemAttributeGroupDto(testItemAttributeGroupRepository.findById(id).orElseThrow(() -> new UserInformException("Test Sample id: " + id)), new TestItemAttributeGroupDto());
    }

    @Override
    public List<TestItemAttributeGroupDto> getAllTestItemAttributeGroup() {
        List<TestItemAttributeGroupDto> testItemAttributeGroupDtoList = new ArrayList<>();
        return TestItemAttributeGroupTransformService.toTestAttributeGroupDtoList(testItemAttributeGroupRepository.findAll(), testItemAttributeGroupDtoList);
    }

    @Override
    public List<TestItemAttributeGroupDto> getAllTestItemAttributeGroupByEnabled(Boolean enabled) {
        return TestItemAttributeGroupTransformService.toTestAttributeGroupDtoList(testItemAttributeGroupRepository.findAllByEnabled(enabled), new ArrayList<>());
    }

    @Override
    public boolean isAlreadyTestItemAttributeGroupExistByTestItemAttributeGroupName(String groupName) {
        QTestItemAttributeGroup qTestItemAttributeGroup = QTestItemAttributeGroup.testItemAttributeGroup;
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        booleanBuilder.and(qTestItemAttributeGroup.attributeGroupName.containsIgnoreCase(groupName));
        Optional<TestItemAttributeGroup> optionalTestItemAttributeGroup = testItemAttributeGroupRepository.findOne(booleanBuilder);
        if (optionalTestItemAttributeGroup.isPresent()) {
            return true;
        }
        return false;
    }

    @Override
    public Page<TestItemAttributeGroupDto> getTestItemAttributeGroupPage(GlobalTextSearchDto globalTextSearchDto) {

        Predicate predicate = TestAttributeGroupPredicate.searchTestItemAttributeGroup(globalTextSearchDto);

        if (Objects.nonNull(globalTextSearchDto.getPage())) {
            Pageable pageable = PageRequest.of(globalTextSearchDto.getPage(), globalTextSearchDto.getSize(), Sort.by("createdDate").descending());

            Page<TestItemAttributeGroup> testItemAttributeGroupPage = testItemAttributeGroupRepository.findAll(predicate, pageable);

            List<TestItemAttributeGroupDto> testItemAttributeGroupDtoList = TestItemAttributeGroupTransformService
                    .toTestAttributeGroupDtoList(testItemAttributeGroupPage.getContent(), new ArrayList<>());

            return new PageImpl<>(testItemAttributeGroupDtoList, pageable, testItemAttributeGroupPage.getTotalElements());

        } else {
            List<TestItemAttributeGroup> testItemAttributeGroupList = Lists.newArrayList(testItemAttributeGroupRepository.findAll(predicate));

            List<TestItemAttributeGroupDto> testItemAttributeGroupDtoList = TestItemAttributeGroupTransformService
                    .toTestAttributeGroupDtoList(testItemAttributeGroupList, new ArrayList<>());

            return new PageImpl<>(testItemAttributeGroupDtoList);
        }

    }


}
