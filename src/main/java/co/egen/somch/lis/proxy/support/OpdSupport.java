package co.egen.somch.lis.proxy.support;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.dto.InvoiceDto;
import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.proxy.opdService.OpdApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class OpdSupport {

    private final OpdApi opdApi;

    public PatientTest getPatientTestInfo(String prescriptionId) {
        ApiResponse<InvoiceDto> apiResponse = opdApi.getPrescriptionInfo(prescriptionId).getBody();
        assert apiResponse != null;
        return null;
    }
}
