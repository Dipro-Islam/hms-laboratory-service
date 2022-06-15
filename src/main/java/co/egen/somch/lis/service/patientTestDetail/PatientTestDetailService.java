package co.egen.somch.lis.service.patientTestDetail;

import co.egen.somch.lis.dto.PatientTestDetailDto;
import org.springframework.data.domain.Page;

public interface PatientTestDetailService {
    PatientTestDetailDto save(PatientTestDetailDto patientTestDetailDto);
    PatientTestDetailDto update(PatientTestDetailDto patientTestDetailDto);
    void delete(String id);
    PatientTestDetailDto getById(String id);
    Page<PatientTestDetailDto> searchPatientTestDetailPage(PatientTestDetailDto patientTestDetailDto);
}
