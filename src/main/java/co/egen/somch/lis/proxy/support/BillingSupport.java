package co.egen.somch.lis.proxy.support;

import co.egen.somch.common.dto.billing_service.InvoiceDetailDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.lis.dto.InvoiceDto;
import co.egen.somch.lis.entity.PatientTest;
import co.egen.somch.lis.proxy.billingService.BillingApi;
import co.egen.somch.lis.service.transform.InvoiceTransform;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class BillingSupport {
    private final BillingApi billingApi;

    public PatientTest getPatientTestInfo(String invoiceId) {
        ApiResponse<InvoiceDto> apiResponse = billingApi.getInvoiceInfo(invoiceId).getBody();
        assert apiResponse != null;
        //return InvoiceTransform.toPatientTest(apiResponse.getData(), new PatientTest());
        return null;
    }

    public Boolean approveDraftBillItems(List<String> invoiceDetailIdList) {
        ApiResponse<List<InvoiceDetailDto>> response = billingApi.approveDraftBillItems(invoiceDetailIdList).getBody();
        assert response != null;
        return response.getMessage().contains("Success");
    }

    public Boolean performedBillItems(List<String> invoiceDetailIdList){
        ApiResponse<List<InvoiceDetailDto>> response=billingApi.performedBillItems(invoiceDetailIdList).getBody();
        assert response != null;
        return response.getMessage().contains("Success");
    }

}
