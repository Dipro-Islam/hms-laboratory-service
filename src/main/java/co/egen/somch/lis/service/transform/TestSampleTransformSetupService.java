package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestSampleSetupDto;
import co.egen.somch.lis.entity.TestSampleSetup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class TestSampleTransformSetupService {
    public static TestSampleSetupDto toTestSampleDto(TestSampleSetup testSampleSetup, TestSampleSetupDto testSampleSetupDto) {
        return testSampleSetupDto.setId(testSampleSetup.getId())
                .setSampleName(testSampleSetup.getSampleName())
                .setSampleCollectionList(testSampleSetup.getSampleCollectionList());
    }

    public static TestSampleSetup toTestSample(TestSampleSetup testSampleSetup, TestSampleSetupDto testSampleSetupDto) {
        return testSampleSetup.setId(testSampleSetupDto.getId())
                .setSampleName(testSampleSetupDto.getSampleName())
                .setSampleCollectionList(testSampleSetupDto.getSampleCollectionList());
    }

    public static List<TestSampleSetupDto> toTestSampleDtoList(List<TestSampleSetup> testSampleSetups, List<TestSampleSetupDto> testSampleSetupDtoList) {
        testSampleSetups.forEach(testSample -> {
            testSampleSetupDtoList.add(toTestSampleDto(testSample, new TestSampleSetupDto()));
        });
        return testSampleSetupDtoList;
    }

    public static Page<TestSampleSetupDto> toTestSampleDtoPage(Page<TestSampleSetup> testSamplePage, Pageable pageable) {
        List<TestSampleSetupDto> testSampleSetupDtos = new ArrayList<>();
        return new PageImpl<>(toTestSampleDtoList(testSamplePage.getContent(), testSampleSetupDtos), pageable, testSamplePage.getTotalElements());
    }
}
