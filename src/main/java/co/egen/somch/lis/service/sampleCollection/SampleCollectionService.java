package co.egen.somch.lis.service.sampleCollection;

import co.egen.somch.lis.dto.SampleCollectionDto;
import org.springframework.data.domain.Page;

public interface SampleCollectionService {
    SampleCollectionDto save(SampleCollectionDto sampleCollectionDto);
    SampleCollectionDto update(SampleCollectionDto sampleCollectionDto);
    void delete(String id);
    SampleCollectionDto getById(String id);
    Page<SampleCollectionDto> searchSampleCollectionPage(SampleCollectionDto sampleCollectionDto);
}
