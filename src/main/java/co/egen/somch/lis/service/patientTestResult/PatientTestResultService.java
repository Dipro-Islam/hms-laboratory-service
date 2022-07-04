package co.egen.somch.lis.service.patientTestResult;

import co.egen.somch.lis.dto.PatientTestResultDto;
import co.egen.somch.lis.projection.PatientTestResultProjection;

import java.util.List;

public interface PatientTestResultService {
    PatientTestResultDto savePatientTestResult(PatientTestResultDto patientTestResultDto);

    PatientTestResultDto updatePatientTestResult(PatientTestResultDto patientTestResultDto);

    void deletePatientTestResult(String id);

    PatientTestResultProjection getPatientTestResult(String id);

    List<PatientTestResultProjection> getAllPatientTestResult();
}
