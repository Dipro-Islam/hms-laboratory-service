package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.entity.SampleCollection;
import co.egen.somch.lis.entity.TestSample;
import co.egen.somch.lis.entity.TestSampleContainer;
import co.egen.somch.lis.projection.PatientTestDetailProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class SampleCollectionTransformService {
    public static SampleCollectionDto toSampleCollectionDto(SampleCollectionDto sampleCollectionDto, SampleCollection sampleCollection) {
        return sampleCollectionDto.setSampleId(sampleCollection.getTestSampleId())
                .setBarcodeUid(sampleCollection.getBarcodeUid())
                .setSampleContainerId(sampleCollection.getTestSampleContainerId())
                .setId(sampleCollection.getId());
    }

    public static SampleCollection toSampleCollection(SampleCollection sampleCollection, SampleCollectionDto sampleCollectionDto) {
        return sampleCollection.setTestSampleId(sampleCollectionDto.getTestSampleDto().getId())
                .setBarcodeUid(sampleCollectionDto.getBarcodeUid())
                .setTestSampleContainerId(sampleCollectionDto.getTestSampleContainerDto().getId())
                .setId(sampleCollectionDto.getId());
    }

    public static SampleCollection toSampleCollection(SampleCollection sampleCollection, PatientTestDetailProjection patientTestDetailProjection) {
        return sampleCollection.setTestSample(new TestSample().setId(patientTestDetailProjection.getTestSampleId()))
                .setTestSampleContainer(new TestSampleContainer().setId(patientTestDetailProjection.getContainerId()))
                .setDepartmentId(patientTestDetailProjection.getDepartmentId())
                .setTestSampleContainerId(patientTestDetailProjection.getContainerId())
                .setTestSampleId(patientTestDetailProjection.getTestSampleId())
                .setBarcodeUid(patientTestDetailProjection.getBarcode())
                .setId(patientTestDetailProjection.getSampleCollectionId())
                .setPatientTest(new PatientTest().setId(patientTestDetailProjection.getPatientTestId()));
    }

    public static List<SampleCollectionDto> toSampleCollectionDtoList(List<SampleCollection> sampleCollections, List<SampleCollectionDto> sampleCollectionDtos) {
        sampleCollections.forEach(sampleCollection -> {
            sampleCollectionDtos.add(toSampleCollectionDto(new SampleCollectionDto(), sampleCollection));
        });
        return sampleCollectionDtos;
    }

    public static List<SampleCollection> toSampleCollectionList(List<SampleCollection> sampleCollections, List<PatientTestDetailProjection> patientTestDetailProjections) {
        patientTestDetailProjections.forEach(patientTestDetailProjection -> {
            sampleCollections.add(toSampleCollection(new SampleCollection(), patientTestDetailProjection));
        });
        return sampleCollections;
    }

    public static Page<SampleCollectionDto> toSampleCollectionDtoPage(Page<SampleCollection> sampleCollectionPage, Pageable pageable) {
        List<SampleCollectionDto> sampleCollectionDtos = new ArrayList<>();
        return new PageImpl<>(toSampleCollectionDtoList(sampleCollectionPage.getContent(), sampleCollectionDtos), pageable, sampleCollectionPage.getTotalElements());
    }

    public static SampleCollectionDto toSampleCollectionDto(SampleCollection sampleCollection) {
        SampleCollectionDto sampleCollectionDto = new SampleCollectionDto();
        sampleCollectionDto.setId(sampleCollection.getId());
        sampleCollectionDto.setBarcodeUid(sampleCollection.getBarcodeUid());
        return sampleCollectionDto;

    }
}
