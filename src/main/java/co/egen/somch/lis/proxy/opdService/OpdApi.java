package co.egen.somch.lis.proxy.opdService;

import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.LaboratoryMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.dto.InvoiceDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "opd-service", fallbackFactory = OpdApiFallbackFactory.class,
        configuration = FeignProxyConfig.class)
public interface OpdApi {
    @GetMapping(LaboratoryMicroServiceUsingFeignApi.OpdFindOnePrescriptionPrescribeByAnyone)
    ResponseEntity<ApiResponse<InvoiceDto>> getPrescriptionInfo(@RequestParam("prescriptionId") String prescriptionId);
}
