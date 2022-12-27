package co.egen.somch.lis.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InvoiceDto extends co.egen.somch.common.dto.billing_service.InvoiceDto {

    private String referenceType;
    private String referenceNumber;

}
