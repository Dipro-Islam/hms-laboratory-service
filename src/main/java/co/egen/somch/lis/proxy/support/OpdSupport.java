package co.egen.somch.lis.proxy.support;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.proxy.opdService.OpdApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class OpdSupport {

    private final OpdApi opdApi;

    public PrescriptionDto getPatientTestInfo(PrescriptionSearchDto searchDto) {
        ApiResponse<PrescriptionDto> apiResponse = opdApi.getPrescriptionInfo(searchDto).getBody();
        assert apiResponse != null;
        return null;
    }
}
