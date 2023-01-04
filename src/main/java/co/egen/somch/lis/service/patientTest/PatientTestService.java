package co.egen.somch.lis.service.patientTest;

import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.lis.dto.PatientTestDto;
import co.egen.somch.lis.projection.PatientTestDetailForResultProjection;
import co.egen.somch.lis.projection.PatientTestResultProjectionTwo;
import co.egen.somch.lis.request_dto.PathologyReportRequestDto;
import javassist.bytecode.DuplicateMemberException;

import java.util.List;

public interface PatientTestService {
    PatientTestDto save(PatientTestDto patientTestDto) throws DuplicateMemberException;

    PatientTestDto update(PatientTestDto patientTestDto);

    void delete(String id);

    PatientTestDto getById(String id);

    PatientTestDto searchPatientTest(PatientTestDto patientTestDto);

    List<PatientTestDetailForResultProjection> searchPatientTestForTestResult(String patientTestId, String testItemId);

    List<PatientTestResultProjectionTwo> getPatientTestForTestResult(PathologyReportRequestDto pathologyReportRequestDto);

    List<PatientTestResultProjectionTwo> getPatientTestForReportByUUID(PathologyReportRequestDto pathologyReportRequestDto);

    PatientTestDto getByTestDetailId(String patientTestDetailId);

    void generatingUUIDForSameDepartmentReports(String patientTestId);

    List<PatientTestResultProjectionTwo> getPatientTestByReportByUUIDForMicrobiology(PathologyReportRequestDto pathologyReportRequestDto);

    List<String> cancelBilling(List<String> invoiceDetailIdList);

    PatientTestDto saveWithDetailByInvoice(InvoiceDto invoiceDto);
}
