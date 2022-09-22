package co.egen.somch.lis.proxy.billingService;

import co.egen.somch.common.dto.billing_service.InvoiceDetailDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.dto.InvoiceDto;
import co.egen.somch.lis.proxy.configuration.ProxyConfigurationLis;
import co.egen.somch.lis.proxy.registrationService.RegistrationAPIFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "billing-service", fallbackFactory = RegistrationAPIFallbackFactory.class,
        configuration = ProxyConfigurationLis.class)
public interface BillingApi {

    @GetMapping("/api/v1/billing/invoice/{invoiceId}")
    ResponseEntity<ApiResponse<InvoiceDto>> getInvoiceInfo(@PathVariable("invoiceId") String invoiceId);

    @PostMapping("/api/v1/billing/invoice-detail/approve-draft-items")
    ResponseEntity<ApiResponse<List<InvoiceDetailDto>>> approveDraftBillItems(@RequestBody List<String> invoiceDetailIdList);
}
