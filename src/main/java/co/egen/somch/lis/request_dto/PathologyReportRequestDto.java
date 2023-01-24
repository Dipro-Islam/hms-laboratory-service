package co.egen.somch.lis.request_dto;

import co.egen.somch.lis.enums.ReportTemplateEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class PathologyReportRequestDto {

    private String patientTestId;
    private String departmentId;
    private String sampleId;
    private String testTemplateId;
    private Boolean reportGroup;
    private String reportNcId;
    private String subTemplateId;
    private boolean islogo;
    ReportTemplateEnum reportTemplateEnum;

}
