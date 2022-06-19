package co.egen.somch.lis.service.sampleCollection;

import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailProjection;
import org.springframework.data.domain.Page;

import java.util.List;

public interface SampleCollectionService {
    SampleCollectionDto save(SampleCollectionDto sampleCollectionDto);
    SampleCollectionDto save(List<PatientTestDetailProjection> patientTestDetailProjectionList);
    SampleCollectionDto update(SampleCollectionDto sampleCollectionDto);
    void delete(String id);
    SampleCollectionDto getById(String id);
    Page<SampleCollectionDto> searchSampleCollectionPage(SampleCollectionDto sampleCollectionDto);
}
