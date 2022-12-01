package co.egen.somch.lis.service.testItemAttributeGroup;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.TestItemAttributeGroupDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TestItemAttributeGroupService {
    TestItemAttributeGroupDto saveTestItemAttributeGroup(TestItemAttributeGroupDto testItemAttributeGroupDto);

    TestItemAttributeGroupDto updateTestItemAttributeGroup(TestItemAttributeGroupDto testItemAttributeGroupDto);

    void deleteTestItemAttributeGroup(String id);

    TestItemAttributeGroupDto getTestItemAttributeGroup(String id);

    List<TestItemAttributeGroupDto> getAllTestItemAttributeGroup();

    Page<TestItemAttributeGroupDto> getTestItemAttributeGroupPage(GlobalTextSearchDto globalTextSearchDto, Pageable pageable);

    List<TestItemAttributeGroupDto> getAllTestItemAttributeGroupByEnabled(Boolean enabled);

    boolean isAlreadyTestItemAttributeGroupExistByTestItemAttributeGroupName(String groupName);
}
