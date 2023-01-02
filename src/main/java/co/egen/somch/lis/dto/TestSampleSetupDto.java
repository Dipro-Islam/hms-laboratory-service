package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.SampleCollection;
import co.egen.somch.lis.entity.TestItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class TestSampleSetupDto {
    private String id;
    private String sampleName;
    private List<TestItemDto> testItemList;
    private List<PatientTestDetailDto> patientTestDetailList;
    private List<SampleCollectionDto> sampleCollectionList;
    private Boolean enabled;
}
