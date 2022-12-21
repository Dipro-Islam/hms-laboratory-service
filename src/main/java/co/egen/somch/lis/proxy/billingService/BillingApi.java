package co.egen.somch.lis.proxy.billingService;

import co.egen.somch.common.dto.billing_service.InvoiceDetailDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.LaboratoryMicroServiceUsingFeignApi;
import co.egen.somch.common.feign.RadiologyMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.dto.InvoiceDto;
import co.egen.somch.lis.proxy.registrationService.RegistrationAPIFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "billing-service", fallbackFactory = RegistrationAPIFallbackFactory.class,
        configuration = FeignProxyConfig.class)
public interface BillingApi {

    @GetMapping(LaboratoryMicroServiceUsingFeignApi.BillingAPISInvoiceById)
    ResponseEntity<ApiResponse<InvoiceDto>> getInvoiceInfo(@RequestParam("invoiceId") String invoiceId);

    @PostMapping(LaboratoryMicroServiceUsingFeignApi.BillingAPISApproveDraftBillItemS)
    ResponseEntity<ApiResponse<List<InvoiceDetailDto>>> approveDraftBillItems(@RequestBody List<String> invoiceDetailIdList);

    @PostMapping(LaboratoryMicroServiceUsingFeignApi.BillingServiceAPIPerformedItems)
    ResponseEntity<ApiResponse<List<InvoiceDetailDto>>> performedBillItems(@RequestBody List<String> invoiceDetailIdList);
}
