package co.egen.somch.lis.proxy.opdService;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.LaboratoryMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "opd-service", fallbackFactory = OpdApiFallbackFactory.class,
        configuration = FeignProxyConfig.class)
public interface OpdApi {
    @GetMapping(LaboratoryMicroServiceUsingFeignApi.OpdFindOnePrescriptionPrescribeByAnyone)
    ResponseEntity<ApiResponse<PrescriptionDto>> getPrescriptionInfo(@RequestBody PrescriptionSearchDto searchDto);
}
