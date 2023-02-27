package co.egen.somch.lis.controller;

import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.PatientDetailsSearchRadiologyDto;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.PatientTestDetailSearchDto;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.projection.PatientTestDetailProjection;
import co.egen.somch.lis.projection.ResultDataForRadiologyReportProjection;
import co.egen.somch.lis.projection.ResultEntryProjection;
import co.egen.somch.lis.service.patientTestDetail.PatientTestDetailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jasperreports.engine.JRException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/patient-test-detail", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class PatientTestDetailController extends BadRequestHandler {

    private final ApiResponseEntityFactory apiResponseEntityFactory;
    private final PatientTestDetailService patientTestDetailService;

    //todo no need , use searchPatientTest with PatientTestDetailSearchDto => patientTestDetailId;
    @GetMapping()
    public ResponseEntity<ApiResponse<PatientTestDetailProjection>> getById(@RequestParam("id") String id) {
        return null;
    }

    @PostMapping("/search-patient-test-detail")
    public ResponseEntity<ApiResponse<Page<PatientTestDetailProjection>>> searchPatientTest(
            @RequestBody PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (CollectionUtils.isEmpty(patientTestDetailSearchDto.getDepartmentIdList()))
            return apiResponseEntityFactory.badRequest("Department id list cannot be empty");
        return apiResponseEntityFactory.getResponse(
          patientTestDetailService.searchPatientTestDetailPage(patientTestDetailSearchDto));
    }

    @PostMapping("/search/with-patient-test-and-test-item")
    public ResponseEntity<ApiResponse<Page<PatientTestDetailDto>>> searchPatientTestDetailWithPatientTestAndTestItem(
            @RequestBody PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (CollectionUtils.isEmpty(patientTestDetailSearchDto.getDepartmentIdList()))
            return apiResponseEntityFactory.badRequest("Department id list cannot be empty");
        return apiResponseEntityFactory.getResponse(
          patientTestDetailService.searchPatientTestDetailWithPatientTestAndTestItem(patientTestDetailSearchDto));
    }

    @PostMapping("/search/with-patient-test-and-test-item2")
    public ResponseEntity<ApiResponse<PatientTestDetailDto>> searchPatientTestDetailWithPatientTestAndTestItem2(
            @RequestBody PatientTestDetailSearchDto patientTestDetailSearchDto) {
        return apiResponseEntityFactory.getResponse(
          patientTestDetailService.searchPatientTestDetailWithPatientTestAndTestItem2(patientTestDetailSearchDto));
    }

    @PostMapping("/search/with-patient-test-and-test-item-and-sample-collection")
    public ResponseEntity<ApiResponse<Page<PatientTestDetailDto>>> searchPatientTestDetailWithPatientTestAndTestItemAndSampleCollection(
            @RequestBody PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (CollectionUtils.isEmpty(patientTestDetailSearchDto.getDepartmentIdList()))
            return apiResponseEntityFactory.badRequest("Department id list cannot be empty");
        return apiResponseEntityFactory.getResponse(
          patientTestDetailService.searchPatientTestDetailWithPatientTestAndTestItemAndSampleCollection(patientTestDetailSearchDto));
    }


    @PostMapping("/search/with-patient-test-and-test-item-and-sample-collection-and-sample-container")
    public ResponseEntity<ApiResponse<Page<PatientTestDetailDto>>> searchPatientTestDetailWithPatientTestAndTestItemAndSampleCollectionAndSampleContainer(
            @RequestBody PatientTestDetailSearchDto patientTestDetailSearchDto) {
        if (CollectionUtils.isEmpty(patientTestDetailSearchDto.getDepartmentIdList()))
            return apiResponseEntityFactory.badRequest("Department id list cannot be empty");
        return apiResponseEntityFactory.getResponse(
          patientTestDetailService.searchPatientTestDetailWithPatientTestAndTestItemAndSampleCollectionAndTestSampleContainer(patientTestDetailSearchDto));
    }

    //todo no need , use searchPatientTest
    @PostMapping("/list-search")
    public ResponseEntity<ApiResponse<Page<ResultEntryProjection>>> patientDetailsList(
      @RequestBody PatientTestDetailSearchDto patientTestDetailSearchDto) {
//        if (CollectionUtils.isEmpty(patientTestDetailSearchDto.getDepartmentIdList()))
//            return apiResponseEntityFactory.badRequest("Department id list cannot be empty");
        return apiResponseEntityFactory.getResponse(
          patientTestDetailService.patientDetailsList(patientTestDetailSearchDto));
    }



    @PostMapping("/generate-test-sample-barcode")
    public ResponseEntity<?> getSampleCollectionBarcode(
            @Valid @RequestBody List<PatientTestDetailProjection> patientTestDetailProjections) throws JRException {
        String fileName = UUID.randomUUID().toString().concat(".pdf");
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("filename", fileName);
        return ResponseEntity.status(HttpStatus.OK).headers(headers)
                .body(patientTestDetailService.generateBarcodeLabel(patientTestDetailProjections));
    }

    @PutMapping("/update-print")
    public ResponseEntity<ApiResponse<Boolean>> updatePrintStatus(@RequestParam("patientTestDetailId") String patientTestDetailId) {
        return apiResponseEntityFactory.getResponse(patientTestDetailService.updatePrint(patientTestDetailId));
    }

    @PostMapping("/update-for-sample-receive")
    public ResponseEntity<ApiResponse<String>> updateForSampleReceive(@RequestParam String patientTestDetailId) {
        return apiResponseEntityFactory.getResponse(
                patientTestDetailService.updateForSampleReceive(patientTestDetailId));
    }

    @PostMapping("/patient-test-detail-for-ehr")
    public ResponseEntity<ApiResponse<Page<PatientTestDetailDto>>> patientTestDetailForEhr(
            @RequestBody PatientTestDetailSearchDto patientTestDetailSearchDto) {
        return apiResponseEntityFactory.getResponse(
                patientTestDetailService.patientTestDetailForEhr(patientTestDetailSearchDto));
    }

    @PostMapping("/patient-test-with-test-detail-and-test-detail-result")
    public ResponseEntity<ApiResponse<Page<PatientTestDetailDto>>> getPatientTestWithTestDetailAndTestDetailResult(
            @RequestBody PatientTestDetailSearchDto patientTestDetailSearchDto) {
        return apiResponseEntityFactory.getResponse(
                patientTestDetailService.patientTestDetailWithTestItemAndTestDetailResult(patientTestDetailSearchDto));
    }

}
