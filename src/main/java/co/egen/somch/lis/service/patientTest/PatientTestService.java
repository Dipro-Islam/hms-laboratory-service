package co.egen.somch.lis.service.patientTest;

import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailForResultProjection;
import co.egen.somch.lis.dto.projection.PatientTestResultProjection;
import co.egen.somch.lis.request_dto.PathologyReportRequestDto;

import java.util.List;

public interface PatientTestService {
    PatientTestDto save(PatientTestDto patientTestDto);

    PatientTestDto update(PatientTestDto patientTestDto);

    void delete(String id);

    PatientTestDto getById(String id);

    PatientTestDto searchPatientTest(PatientTestDto patientTestDto);

    List<PatientTestDetailForResultProjection> searchPatientTestForTestResult(String patientTestId, String testItemId);

    List<PatientTestResultProjection> getPatientTestForTestResult(PathologyReportRequestDto pathologyReportRequestDto);

    List<PatientTestResultProjection> getPatientTestForReportByUUID(PathologyReportRequestDto pathologyReportRequestDto);

    PatientTestDto getByTestDetailId(String patientTestDetailId);

    void generatingUUIDForSameDepartmentReports(String patientTestId);

    List<PatientTestResultProjection> getPatientTestByReportByUUIDForMicrobiology(PathologyReportRequestDto pathologyReportRequestDto);
}
