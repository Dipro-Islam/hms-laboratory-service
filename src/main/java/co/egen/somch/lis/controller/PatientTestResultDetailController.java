package co.egen.somch.lis.controller;

import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.PatientTestResultEntrySaveDto;
import co.egen.somch.lis.dto.PatientTestResultUpdateStatusDto;
import co.egen.somch.lis.dto.ReportStatusUpdateDto;
import co.egen.somch.lis.dto.ResultEntryFetchDto;
import co.egen.somch.lis.enums.PathologyStatusEnum;
import co.egen.somch.lis.projection.PatientTestResultEntryProjection;
import co.egen.somch.lis.service.patientTestResult.PatientTestResultService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/patient-test-result-detail")
@Slf4j
@RequiredArgsConstructor
public class PatientTestResultDetailController {

    public static final String REPORT_RECEIVE_MESSAGE = "Report Received";
    public static final String REPORT_DELIVERED_MESSAGE = "Report Delivered";

    public static final String REPORT_RECEIVE_STATUS = "REPORT_RECEIVE";
    public static final String REPORT_DELIVERED_STATUS = "REPORT_DELIVER";

    private final ApiResponseEntityFactory apiResponseEntityFactory;

    private final PatientTestResultService patientTestResultService;

    @PostMapping("/get-reports")
    public ResponseEntity<ApiResponse<List<PatientTestResultEntryProjection>>> patientTestDetailStatusUpdate(
            @RequestBody ResultEntryFetchDto resultEntryFetchDto) {
        return apiResponseEntityFactory.getResponse(patientTestResultService.getAllPatientTestResultDetail(resultEntryFetchDto));
    }

    @PostMapping("/get-reports/microbiology")
    public ResponseEntity<ApiResponse<List<PatientTestResultEntryProjection>>> getAllPatientTestResultDetailMicrobiology(
            @RequestBody ResultEntryFetchDto resultEntryFetchDto) {
        return apiResponseEntityFactory.getResponse(
                patientTestResultService.getAllPatientTestResultDetailMicrobiology(resultEntryFetchDto));
    }

    @PostMapping("/update-test-status")
    public ResponseEntity<?> patientTestDetailStatusUpdate(@RequestBody PatientTestResultUpdateStatusDto patientTestResultUpdateStatusDto) {
        patientTestResultService.patientTestDetailStatusUpdate(patientTestResultUpdateStatusDto);
        return apiResponseEntityFactory.getResponse(HttpStatus.OK);
    }

    @PostMapping("/update-report-status")
    public ResponseEntity<?> patientTestDetailStatusUpdate(
            @RequestBody ReportStatusUpdateDto reportStatusUpdateDto) {
        return apiResponseEntityFactory.updateResponse(patientTestResultService.reportStatusUpdateByReportNcId(reportStatusUpdateDto));
    }

    @PutMapping("/update-report-status-patient-test-detail-id")
    public ResponseEntity<ApiResponse<PatientTestDetailDto>> reportStatusUpdateByPatientTestDetailId(@RequestParam(value = "patientTestDetailId", defaultValue = "") String patientTestDetailId,
                                                                                                     @RequestParam("status") String status,
                                                                                                     @RequestParam(value = "reportNcId", defaultValue = "") String reportNcId) {

        PatientTestDetailDto patientTestDetailDto = null;
        List<PatientTestDetailDto> patientTestDetailDtoList = new ArrayList<>();
        if (StringUtils.isNotEmpty(patientTestDetailId)) {
            patientTestDetailDto = patientTestResultService.reportStatusUpdateByPatientTestDetailId(patientTestDetailId, status);
            if (Objects.equals(patientTestDetailDto.getStatus(), PathologyStatusEnum.REPORT_RECEIVED)) {
                return apiResponseEntityFactory.updateResponse(REPORT_RECEIVE_MESSAGE, patientTestDetailDto);
            } else if (Objects.equals(patientTestDetailDto.getStatus(), PathologyStatusEnum.REPORT_DELIVERED)) {
                return apiResponseEntityFactory.updateResponse(REPORT_DELIVERED_MESSAGE, patientTestDetailDto);
            } else {
                throw new UserInformException("Unknown Laboratory Report Status.");
            }
        } else if (StringUtils.isNotEmpty(reportNcId)) {
            if (patientTestResultService.isReportNcIdExist(reportNcId)) {
                patientTestDetailDtoList = patientTestResultService.reportStatusUpdateByReportNcID(reportNcId, status);
                if (Objects.equals(status, REPORT_RECEIVE_STATUS)) {
                    return apiResponseEntityFactory.updateResponse(REPORT_RECEIVE_MESSAGE);
                } else if (Objects.equals(status, REPORT_DELIVERED_STATUS)) {
                    return apiResponseEntityFactory.updateResponse(REPORT_DELIVERED_MESSAGE);
                } else {
                    throw new UserInformException("Unknown Laboratory Report Status.");
                }
            } else{
                return apiResponseEntityFactory.notFound("Report nc id is not found");
            }
        } else {
            throw new UserInformException("Invalid Patient Test Detail Id/Report Id)");
        }
    }

    @PostMapping("/save-entry")
    public ResponseEntity<ApiResponse<List<PatientTestResultEntryProjection>>> saveResultEntry(
            @RequestBody PatientTestResultEntrySaveDto patientTestResultEntrySaveDto) {
        return null;
    }

}
