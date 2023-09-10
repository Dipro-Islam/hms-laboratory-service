package co.egen.somch.lis.service;


import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.enums.billing_service.InvoiceCreationSource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class CommonService {

    public Boolean isInvoiceFromIPD(InvoiceDto invoiceDto) {

        if(invoiceDto.getInvoiceCreationSource().equals(InvoiceCreationSource.PATHOLOGY_IPD)
                || invoiceDto.getInvoiceCreationSource().equals(InvoiceCreationSource.BLOOD_BANK_IPD)
                || invoiceDto.getInvoiceCreationSource().equals(InvoiceCreationSource.LABORATORY_IPD)) {
            return true;
        }

        return false;
    }
}
