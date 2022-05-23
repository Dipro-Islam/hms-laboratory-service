package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestSampleDto;
import co.egen.somch.lis.entity.TestSample;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class TestSampleTransformService {
    public static TestSampleDto toTestSampleDto(TestSample testSample, TestSampleDto testSampleDto) {
        return testSampleDto.setId(testSample.getId())
                .setSampleName(testSample.getSampleName())
                .setSampleCollectionList(testSample.getSampleCollectionList());
    }

    public static TestSample toTestSample(TestSample testSample, TestSampleDto testSampleDto) {
        return testSample.setId(testSampleDto.getId())
                .setSampleName(testSampleDto.getSampleName())
                .setSampleCollectionList(testSampleDto.getSampleCollectionList());
    }

    public static List<TestSampleDto> toTestSampleDtoList(List<TestSample> testSamples, List<TestSampleDto> testSampleDtoList) {
        testSamples.forEach(testSample -> {
            testSampleDtoList.add(toTestSampleDto(testSample, new TestSampleDto()));
        });
        return testSampleDtoList;
    }

    public static Page<TestSampleDto> toTestSampleDtoPage(Page<TestSample> testSamplePage, Pageable pageable) {
        List<TestSampleDto> testSampleDtos = new ArrayList<>();
        return new PageImpl<>(toTestSampleDtoList(testSamplePage.getContent(), testSampleDtos), pageable, testSamplePage.getTotalElements());

    }
}
