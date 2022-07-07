package co.egen.somch.lis.service.patientTest;

import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailFroResultProjection;

import java.util.List;

public interface PatientTestService {
    PatientTestDto save(PatientTestDto patientTestDto);
    PatientTestDto update(PatientTestDto patientTestDto);
    void delete(String id);
    PatientTestDto getById(String id);
    PatientTestDto searchPatientTest(PatientTestDto patientTestDto);
    List<PatientTestDetailFroResultProjection> searchPatientTestForTestResult(String patientTestId, String testItemId);
}
