package co.egen.somch.lis.service.patientTestResultLog;

import co.egen.somch.lis.entity.PatientTestResult;

import java.util.List;

public interface PatientTestResultLogService {
    void saveLog(List<PatientTestResult> patientTestResultList);
}
