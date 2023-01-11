package co.egen.somch.lis.projection;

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

    @QueryProjection
    public PathologyReportRequestProjection(String patientTestId, String departmentId, String sampleId, String templateId, Boolean reportGroup, String reportNcId) {
        this.patientTestId = patientTestId;
        this.departmentId = departmentId;
        this.sampleId = sampleId;
        this.templateId = templateId;
        this.reportGroup = reportGroup;
        this.reportNcId = reportNcId;
    }

}
