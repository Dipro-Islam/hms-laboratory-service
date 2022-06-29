package co.egen.somch.lis.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.SampleCollectionBarcodeDto;
import co.egen.somch.lis.dto.SampleCollectionDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailProjection;
import co.egen.somch.lis.enums.StatusEnum;
import co.egen.somch.lis.service.sampleCollection.SampleCollectionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JRException;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path="/sample-collection", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
@Tag(name = "SampleCollectionController", description = "SampleCollectionController description")
public class SampleCollectionController {
    private final ApiResponseEntityFactory apiResponseEntityFactory;
    private final SampleCollectionService sampleCollectionService;

    @PostMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<SampleCollectionDto>> save(@Valid @RequestBody SampleCollectionDto sampleCollectionDto) {
        log.info("Saving sample collection", sampleCollectionDto);
        return apiResponseEntityFactory.saveResponse(StatusEnum.SAVE_SUCCESSFULLY.getValue(), sampleCollectionService.save(sampleCollectionDto));
    }

    @PostMapping("/save")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<SampleCollectionDto>> save(@Valid @RequestBody List<PatientTestDetailProjection> patientTestDetailProjection) {
        log.info("Saving sample collection", patientTestDetailProjection);
        return apiResponseEntityFactory.saveResponse(sampleCollectionService.save(patientTestDetailProjection));
    }

    @PutMapping()
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<SampleCollectionDto>> update(@Valid @RequestBody SampleCollectionDto sampleCollectionDto) {
        log.info("updating sample collection", sampleCollectionDto);
        return apiResponseEntityFactory.updateResponse(StatusEnum.UPDATE_SUCCESSFULLY.getValue(),
                sampleCollectionService.update(sampleCollectionDto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
        sampleCollectionService.delete(id);
        return apiResponseEntityFactory.deleteResponse();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<SampleCollectionDto>> getById(@PathVariable("id") String id) {
        return apiResponseEntityFactory.getResponse(sampleCollectionService.getById(id));
    }

    @PostMapping("/search")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<Page<SampleCollectionDto>>> searchSampleCollection(@RequestBody SampleCollectionDto sampleCollectionDto) {
        return apiResponseEntityFactory.getResponse(sampleCollectionService.searchSampleCollectionPage(sampleCollectionDto));
    }

    @PostMapping("/generate-barcode")
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<SampleCollectionBarcodeDto>>> generateBarcode(@Valid @RequestBody List<String> barcodeUids) {
        return apiResponseEntityFactory.getResponse(sampleCollectionService.getSampleCollectionBarcodeReportInfos(barcodeUids));
    }

    @PreAuthorize("hasAnyRole('system-admin')")
    @PostMapping("/generate-test-sample-barcode")
    public ResponseEntity<?> getDepartmentSerialSlip(@Valid @RequestBody List<String> barcodeUids) throws JRException {
        String fileName = UUID.randomUUID().toString().concat(".pdf");
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("filename", fileName);
        return ResponseEntity.status(HttpStatus.OK).headers(headers)
                .body(sampleCollectionService.generateBarcodeLabel(barcodeUids));
    }

}
