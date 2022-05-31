package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestSampleContainerDto;
import co.egen.somch.lis.entity.TestSampleContainer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class TestSampleContainerSetupTransformService {
    public static TestSampleContainerDto totoTestSampleContainerDto(TestSampleContainer testSampleContainer, TestSampleContainerDto testSampleContainerDto) {
        return testSampleContainerDto.setId(testSampleContainer.getId())
                .setSampleContainerName(testSampleContainer.getSampleContainerName())
                .setSampleCollectionList(testSampleContainer.getSampleCollectionList());
    }

    public static TestSampleContainer toTestSampleContainer(TestSampleContainer testSampleContainer, TestSampleContainerDto testSampleContainerDto) {
        return testSampleContainer.setId(testSampleContainerDto.getId())
                .setSampleContainerName(testSampleContainerDto.getSampleContainerName())
                .setSampleCollectionList(testSampleContainerDto.getSampleCollectionList());
    }

    public static List<TestSampleContainerDto> toTestSampleContainerDtoList(List<TestSampleContainer> testSampleContainerList, List<TestSampleContainerDto> testSampleContainerDtoList) {
        testSampleContainerList.forEach(testSampleContainer -> {
            testSampleContainerDtoList.add(totoTestSampleContainerDto(testSampleContainer, new TestSampleContainerDto()));
        });
        return testSampleContainerDtoList;
    }

    public static Page<TestSampleContainerDto> toTestSampleContainerPage(Page<TestSampleContainer> testSampleContainerPage, Pageable pageable) {
        List<TestSampleContainerDto> testSampleContainerDtoList = new ArrayList<>();
        return new PageImpl<>(toTestSampleContainerDtoList(testSampleContainerPage.getContent(), testSampleContainerDtoList), pageable, testSampleContainerPage.getTotalElements());
    }
}
