package co.egen.somch.lis.service.MicrobiologyResult;

import co.egen.somch.lis.dto.MicrobiologyResultSaveDto;
import co.egen.somch.lis.projection.MicrobiologyReportProjection;

public interface MicrobiologyResultService {
    MicrobiologyResultSaveDto saveMicrobiologyResult(MicrobiologyResultSaveDto microbiologyResultSaveDto);

    MicrobiologyResultSaveDto updateMicrobiologyResult(MicrobiologyResultSaveDto microbiologyResultSaveDto);

    MicrobiologyReportProjection getMicrobiologyResultByPatientTestDetailId(String id);
}
