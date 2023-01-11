package co.egen.somch.lis.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class TestSampleDto {

    private String id;

    private String sampleName;

    private List<TestItemDto> testItemDtoList;

    private List<PatientTestDetailDto> patientTestDetailDtoList;

    private List<SampleCollectionDto> sampleCollectionDtoList;
}
