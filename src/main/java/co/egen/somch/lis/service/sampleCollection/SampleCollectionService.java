package co.egen.somch.lis.service.sampleCollection;

import co.egen.somch.lis.dto.SampleCollectionBarcodeDto;
import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailProjection;
import net.sf.jasperreports.engine.JRException;
import org.springframework.data.domain.Page;

import java.util.List;

public interface SampleCollectionService {
    SampleCollectionDto save(SampleCollectionDto sampleCollectionDto);
    String save(List<PatientTestDetailProjection> patientTestDetailProjectionList);
    SampleCollectionDto update(SampleCollectionDto sampleCollectionDto);
    void delete(String id);
    SampleCollectionDto getById(String id);
    byte[] generateBarcodeLabel(List<String> barcodes) throws JRException;
    List<SampleCollectionBarcodeDto> getSampleCollectionBarcodeReportInfos(List<String> barcodes);
    Page<SampleCollectionDto> searchSampleCollectionPage(SampleCollectionDto sampleCollectionDto);
}
