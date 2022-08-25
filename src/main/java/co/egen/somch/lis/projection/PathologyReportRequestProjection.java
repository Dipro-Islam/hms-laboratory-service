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
    private String testTemplateId;
    private Integer reportGroup;
    private String reportUUID;

    @QueryProjection
    public PathologyReportRequestProjection(String patientTestId, String departmentId, String sampleId, String testTemplateId, Integer reportGroup, String reportUUID) {
        this.patientTestId = patientTestId;
        this.departmentId = departmentId;
        this.sampleId = sampleId;
        this.testTemplateId = testTemplateId;
        this.reportGroup = reportGroup;
        this.reportUUID = reportUUID;
    }

}
