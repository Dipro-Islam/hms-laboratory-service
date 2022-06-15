package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestItemAttributeGroupDto;
import co.egen.somch.lis.entity.TestItemAttributeGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class TestItemAttributeGroupTransformService {
    public static TestItemAttributeGroupDto toTestItemAttributeGroupDto(TestItemAttributeGroup testItemAttributeGroup, TestItemAttributeGroupDto testItemAttributeGroupDto) {
        return testItemAttributeGroupDto
                .setAttributeGroupName(testItemAttributeGroup.getAttributeGroupName())
                .setEnabled(testItemAttributeGroup.getEnabled())
                .setId(testItemAttributeGroup.getId());
    }

    public static TestItemAttributeGroup toTestItemAttributeGroup(TestItemAttributeGroup testItemAttributeGroup, TestItemAttributeGroupDto testItemAttributeGroupDto) {
        return testItemAttributeGroup.setAttributeGroupName(testItemAttributeGroupDto.getAttributeGroupName()).setId(testItemAttributeGroupDto.getId());
    }

    public static List<TestItemAttributeGroupDto> toTestAttributeGroupDtoList(List<TestItemAttributeGroup> testItemAttributeGroupList, List<TestItemAttributeGroupDto> testItemAttributeGroupDtoList) {
        testItemAttributeGroupList.forEach(testSampleContainer -> {
            testItemAttributeGroupDtoList.add(toTestItemAttributeGroupDto(testSampleContainer, new TestItemAttributeGroupDto()));
        });
        return testItemAttributeGroupDtoList;
    }

    public static Page<TestItemAttributeGroupDto> toTestSampleDtoPage(Page<TestItemAttributeGroup> testItemAttributeGroupPage, Pageable pageable) {
        List<TestItemAttributeGroupDto> testItemAttributeGroupDtoList = new ArrayList<>();
        return new PageImpl<>(toTestAttributeGroupDtoList(testItemAttributeGroupPage.getContent(), testItemAttributeGroupDtoList), pageable, testItemAttributeGroupPage.getTotalElements());
    }
}
