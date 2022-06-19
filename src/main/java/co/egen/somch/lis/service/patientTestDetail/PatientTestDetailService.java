package co.egen.somch.lis.service.patientTestDetail;

import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.projection.PatientTestDetailProjection;
import org.springframework.data.domain.Page;

public interface PatientTestDetailService {
    PatientTestDetailDto save(PatientTestDetailDto patientTestDetailDto);
    PatientTestDetailDto update(PatientTestDetailDto patientTestDetailDto);
    void delete(String id);
    PatientTestDetailDto getById(String id);
    Page<PatientTestDetailProjection> searchPatientTestDetailPage(PatientTestDetailDto patientTestDetailDto);
}
