package co.egen.somch.lis.proxy.billingService;

import co.egen.somch.common.dto.billing_service.InvoiceDetailDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.lis.dto.InvoiceDto;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BillingAPIFallbackFactory implements FallbackFactory<BillingApi> {

    private final ApiResponseEntityFactory apiResponseEntityFactory;


    @Override
    public BillingApi create(Throwable cause) {
        return new BillingApi() {
            @Override
            public ResponseEntity<ApiResponse<InvoiceDto>> getInvoiceInfo(String invoiceId) {
                return apiResponseEntityFactory.errorResponse("Billing Invoice-service Error");
            }

            @Override
            public ResponseEntity<ApiResponse<List<InvoiceDetailDto>>> approveDraftBillItems(List<String> invoiceDetailIdList) {
                return apiResponseEntityFactory.errorResponse("Draft approval Billing Invoice-service Error");
            }

            @Override
            public ResponseEntity<ApiResponse<List<InvoiceDetailDto>>> performedBillItems(List<String> invoiceDetailIdList) {

                return apiResponseEntityFactory.errorResponse("Performed items-service Error");
            }
        };
    }
}
