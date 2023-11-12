package co.egen.somch.lis.proxy.support;

import co.egen.somch.common.dto.clinical_service.BloodDonorRegistrationDto;
import co.egen.somch.common.dto.clinical_service.request_dto.BloodDonorRegistrationSearchDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.proxy.clinicalService.ClinicalApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClinicalSupport {
    private final ClinicalApi clinicalApi;

    public Boolean findBloodDonorInfo(BloodDonorRegistrationSearchDto bloodDonorRegistrationSearchDto){
        ApiResponse<BloodDonorRegistrationDto> response = clinicalApi.findBloodDonorInfo(bloodDonorRegistrationSearchDto).getBody();
        assert response != null;
        return response.getMessage().contains("Success");
    }

}
