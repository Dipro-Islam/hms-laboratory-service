package co.egen.somch.lis.service.patientTestDetail;

import co.egen.somch.lis.dto.PatientDetailsSearchDto;
import co.egen.somch.lis.dto.PatientDetailsSearchRadiologyDto;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.dto.PatientTestDetailReportDto;
import co.egen.somch.lis.projection.PatientTestDetailProjection;
import co.egen.somch.lis.projection.ResultDataForRadiologyReportProjection;
import co.egen.somch.lis.projection.ResultEntryProjection;
import net.sf.jasperreports.engine.JRException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PatientTestDetailService {
    PatientTestDetailDto save(PatientTestDetailDto patientTestDetailDto);

    PatientTestDetailDto update(PatientTestDetailDto patientTestDetailDto);

    void delete(String id);

    PatientTestDetailProjection getById(String id);

    PatientTestDetailDto getByTestItemIdAndPatientTestId(String testItemId, String patientTestId);

    Page<PatientTestDetailProjection> searchPatientTestDetailPage(PatientTestDetailReportDto patientTestDetailReportDto);

    Page<ResultEntryProjection> patientDetailsList(PatientDetailsSearchDto patientDetailsSearchDto);

    byte[] generateBarcodeLabel(List<PatientTestDetailProjection> patientTestDetailProjections) throws JRException;

    Page<ResultDataForRadiologyReportProjection> patientDetailsListForRadiology(PatientDetailsSearchRadiologyDto patientDetailsSearchRadiologyDto, Pageable pageable);

    boolean updatePrint(String patientTestDetailId);
}
