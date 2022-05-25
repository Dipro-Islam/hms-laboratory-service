package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.PatientTestDetail;
import co.egen.somch.lis.entity.TestSampleContainer;
import co.egen.somch.lis.entity.TestSampleSetup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class SampleCollectionDto {

    private String id;
    private String barcodeUid;
    private TestSampleSetup testSampleSetup;
    private String sampleId;
    private TestSampleContainer testSampleContainer;
    private String sampleContainerId;
    private List<PatientTestDetail> patientTestDetailList;
}
