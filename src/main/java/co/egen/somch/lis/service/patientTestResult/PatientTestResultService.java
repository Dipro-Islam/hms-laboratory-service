package co.egen.somch.lis.service.patientTestResult;

import co.egen.somch.lis.dto.PatientTestResultDto;

import java.util.List;

public interface PatientTestResultService {
    PatientTestResultDto savePatientTestResult(PatientTestResultDto patientTestResultDto);

    PatientTestResultDto updatePatientTestResult(PatientTestResultDto patientTestResultDto);

    void deletePatientTestResult(String id);

    PatientTestResultDto getPatientTestResult(String id);

    List<PatientTestResultDto> getAllPatientTestResultDetail();

    List<PatientTestResultDto> getAllPatientTestResultDetail(String patientTestDetailId);
}
