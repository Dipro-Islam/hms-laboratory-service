package co.egen.somch.lis.service.patientTestResult;

import co.egen.somch.lis.dto.PatientTestResultDto;
import net.sf.jasperreports.engine.JRException;

import java.util.List;

public interface PatientTestResultService {
    PatientTestResultDto savePatientTestResult(PatientTestResultDto patientTestResultDto);

    PatientTestResultDto updatePatientTestResult(PatientTestResultDto patientTestResultDto);

    void deletePatientTestResult(String id);

    PatientTestResultDto getPatientTestResult(String id);

    byte[] generateLaboratoryHematologyReport(String patientTestId, String testItemId) throws JRException;

    List<PatientTestResultDto> getAllPatientTestResultDetail();

    List<PatientTestResultDto> getAllPatientTestResultDetail(String patientTestDetailId);
}
