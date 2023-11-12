package co.egen.somch.lis.proxy.clinicalService;

import co.egen.somch.common.dto.billing_service.InvoiceDetailDto;
import co.egen.somch.common.dto.clinical_service.BloodDonorRegistrationDto;
import co.egen.somch.common.dto.clinical_service.request_dto.BloodDonorRegistrationSearchDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.InvoiceDto;
import co.egen.somch.lis.proxy.billingService.BillingApi;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ClinicalAPIFallbackFactory implements FallbackFactory<ClinicalApi> {

    private final ApiResponseEntityFactory apiResponseEntityFactory;


    @Override
    public ClinicalApi create(Throwable cause) {
        return new ClinicalApi() {

            @Override
            public ResponseEntity<ApiResponse<BloodDonorRegistrationDto>> findBloodDonorInfo(BloodDonorRegistrationSearchDto bloodDonorRegistrationSearchDto) {
                return apiResponseEntityFactory.errorResponse("Blood Donor blood-donor-registration service Error");
            }
        };
    }
}
