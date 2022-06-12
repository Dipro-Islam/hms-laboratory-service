package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.entity.Analyzer;
import co.egen.somch.lis.entity.SampleCollection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class SampleCollectionTransformService {
    public static SampleCollectionDto toSampleCollectionDto(SampleCollectionDto sampleCollectionDto, SampleCollection sampleCollection) {
        return sampleCollectionDto.setSampleId(sampleCollection.getSampleId())
                .setBarcodeUid(sampleCollection.getBarcodeUid())
                .setSampleContainerId(sampleCollection.getSampleContainerId())
                .setId(sampleCollection.getId());
    }

    public static SampleCollection toSampleCollection(SampleCollection sampleCollection, SampleCollectionDto sampleCollectionDto) {
        return sampleCollection.setSampleId(sampleCollectionDto.getTestSampleContainer().getId())
                .setBarcodeUid(sampleCollectionDto.getBarcodeUid())
                .setSampleContainerId(sampleCollectionDto.getTestSampleContainer().getId())
                .setId(sampleCollection.getId());
    }

    public static List<SampleCollectionDto> toSampleCollectionDtoList(List<SampleCollection> sampleCollections, List<SampleCollectionDto> sampleCollectionDtos) {
        sampleCollections.forEach(sampleCollection -> {
            sampleCollectionDtos.add(toSampleCollectionDto(new SampleCollectionDto(), sampleCollection));
        });
        return sampleCollectionDtos;
    }

    public static Page<SampleCollectionDto> toSampleCollectionDtoPage(Page<SampleCollection> sampleCollectionPage, Pageable pageable) {
        List<SampleCollectionDto> sampleCollectionDtos = new ArrayList<>();
        return new PageImpl<>(toSampleCollectionDtoList(sampleCollectionPage.getContent(), sampleCollectionDtos), pageable, sampleCollectionPage.getTotalElements());
    }
}
