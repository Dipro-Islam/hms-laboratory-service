package co.egen.somch.lis.projection;

import co.egen.somch.lis.enums.ReportTemplateEnum;
import com.querydsl.core.annotations.QueryProjection;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PathologyReportRequestProjection {

    private String patientTestId;
    private String departmentId;
    private String sampleId;
    private String templateId;
    private Boolean reportGroup;
    private String reportNcId;
    private ReportTemplateEnum reportTemplateEnum;

    @QueryProjection
    public PathologyReportRequestProjection(String patientTestId, String departmentId, String sampleId, String templateId, Boolean reportGroup, String reportNcId, ReportTemplateEnum reportTemplateEnum) {
        this.patientTestId = patientTestId;
        this.departmentId = departmentId;
        this.sampleId = sampleId;
        this.templateId = templateId;
        this.reportGroup = reportGroup;
        this.reportNcId = reportNcId;
        this.reportTemplateEnum = reportTemplateEnum;
    }

}
