package co.egen.somch.lis.request_dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PathologyReportRequestDto {

    private String patientTestId;
    private String departmentId;
    private String sampleId;
    private String testTemplateId;
    private Integer reportGroup;
    private String reportNcId;
    private String subTemplateId;
    private boolean islogo;

}
