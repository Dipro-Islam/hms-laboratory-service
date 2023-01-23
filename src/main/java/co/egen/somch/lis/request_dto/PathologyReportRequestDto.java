package co.egen.somch.lis.request_dto;

import co.egen.somch.lis.enums.ReportTemplateEnum;
import lombok.Getter;
import lombok.Setter;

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
