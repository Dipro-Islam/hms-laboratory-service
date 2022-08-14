package co.egen.somch.lis.dto;

import co.egen.somch.common.dto.billing_service.InvoiceDetailDto;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import java.util.List;

@Getter
@Setter
public class InvoiceDto extends co.egen.somch.common.dto.billing_service.InvoiceDto {
    private String referenceType;
    private String referenceNumber;
}
