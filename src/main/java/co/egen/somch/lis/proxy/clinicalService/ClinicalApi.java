package co.egen.somch.lis.proxy.clinicalService;

import co.egen.somch.common.dto.clinical_service.BloodDonorRegistrationDto;
import co.egen.somch.common.dto.clinical_service.request_dto.BloodDonorRegistrationSearchDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.LaboratoryMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "clinical-service", fallbackFactory = ClinicalAPIFallbackFactory.class,
        configuration = FeignProxyConfig.class)
public interface ClinicalApi {

    @PostMapping(LaboratoryMicroServiceUsingFeignApi.ClinicalServiceAPIDonorInfo)
    ResponseEntity<ApiResponse<BloodDonorRegistrationDto>> findBloodDonorInfo(@RequestBody BloodDonorRegistrationSearchDto bloodDonorRegistrationSearchDto);

}
