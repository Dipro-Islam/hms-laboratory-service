package co.egen.somch.lis.dto;

import co.egen.somch.lis.request_dto.SearchDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class SampleCollectionDto extends SearchDto {

    private String id;
    private String barcodeUid;
    private TestSampleDto testSampleDto;
    private String sampleId;
    private TestSampleContainerDto testSampleContainerDto;
    private String sampleContainerId;
    private String departmentId;
    private List<PatientTestDetailDto> patientTestDetailDtoList;
    private String invoiceId;
    private PatientTestDto patientTestDto;
    private String patientTestId;
}
