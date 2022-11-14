package co.egen.somch.lis.service.MicrobiologyResult;

import co.egen.somch.lis.dto.MicrobiologyReportObjDto;
import co.egen.somch.lis.dto.MicrobiologyResultDto;
import co.egen.somch.lis.projection.MicrobiologyReportObjProjection;
import co.egen.somch.lis.projection.MicrobiologyReportProjection;

import java.util.List;

public interface MicrobiologyResultService {
    MicrobiologyResultDto saveMicrobiologyResult(MicrobiologyResultDto microbiologyResultDto);

    MicrobiologyResultDto updateMicrobiologyResult(MicrobiologyResultDto microbiologyResultDto);

    MicrobiologyReportProjection getMicrobiologyResultByPatientTestDetailId(String id);

    MicrobiologyReportObjDto getMicrobiologyResultObjByPatientTestDetailId(String patientDetailsId);
}
