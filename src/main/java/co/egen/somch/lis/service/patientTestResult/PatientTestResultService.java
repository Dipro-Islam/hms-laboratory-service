package co.egen.somch.lis.service.patientTestResult;

import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.dto.PatientTestResultEntrySaveDto;
import co.egen.somch.lis.dto.PatientTestResultPreviewReportDto;
import co.egen.somch.lis.dto.PatientTestResultUpdateStatusDto;
import co.egen.somch.lis.dto.ReportStatusUpdateDto;
import co.egen.somch.lis.dto.ResultEntryFetchDto;
import co.egen.somch.lis.projection.PatientTestResultEntryProjection;
import co.egen.somch.lis.request_dto.PathologyReportRequestDto;
import co.egen.somch.lis.request_dto.PathologyReportRequestPatientTestDetailIdDto;
import net.sf.jasperreports.engine.JRException;

import java.util.List;

public interface PatientTestResultService {
    PatientTestResultDto savePatientTestResult(PatientTestResultDto patientTestResultDto);

    PatientTestResultDto updatePatientTestResult(PatientTestResultDto patientTestResultDto);

    void deletePatientTestResult(String id);

    PatientTestResultDto getPatientTestResult(String id);

    byte[] generateLaboratoryHematologyReport(PathologyReportRequestDto pathologyReportRequestDto) throws JRException;

    List<PatientTestResultDto> getAllPatientTestResultDetail();

    List<PatientTestResultEntryProjection> getAllPatientTestResultDetail(ResultEntryFetchDto resultEntryFetchDto);

    public Boolean resultEntryAddendum(PatientTestResultEntrySaveDto patientTestResultEntrySaveDto);

    Boolean savePatientTestEntry(PatientTestResultEntrySaveDto patientTestResultEntrySaveDto);

    PathologyReportRequestDto getPathologyReportRequestByPatientTestDetailId(PathologyReportRequestPatientTestDetailIdDto pathologyReportRequestPatientTestDetailIdDto) throws JRException;

    void patientTestDetailStatusUpdate(PatientTestResultUpdateStatusDto patientTestResultUpdateStatusDto);

    PatientTestResultPreviewReportDto generateLaboratoryHematologyPreviewReport(PathologyReportRequestDto pathologyReportRequestDto);

    String reportStatusUpdateByReportUUID(ReportStatusUpdateDto reportStatusUpdateDto);

    List<PatientTestResultEntryProjection> getAllPatientTestResultDetailMicrobiology(ResultEntryFetchDto resultEntryFetchDto);
}
