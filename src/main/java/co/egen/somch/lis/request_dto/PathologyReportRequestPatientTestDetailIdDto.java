package co.egen.somch.lis.request_dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class PathologyReportRequestPatientTestDetailIdDto {

    private String patientTestDetailId;
    private String invoiceDetailId;
    private String donorRegistrationId;
    private boolean islogo;
}
