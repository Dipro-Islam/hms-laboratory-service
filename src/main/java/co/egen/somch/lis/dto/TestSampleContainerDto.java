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
public class TestSampleContainerDto {

    private String id;
    private String sampleContainerName;
    private List<TestItem> testItemList;
    private List<PatientTestDetail> patientTestDetailList;
    private List<SampleCollection> sampleCollectionList;
    private Boolean enabled;
}
