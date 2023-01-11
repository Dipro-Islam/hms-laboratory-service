package co.egen.somch.lis.projection;

import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor

//todo use PathologyReportRequestProjection
public class TestUUIDGenerateHelperProjection {

    private String patientTestDetailId;
    private String departmentId;

    private String testTemplateId;

    private String sampleId;

    private String patientTestId;

    private Boolean reportGroup;

    private String uniqueId;

    private String templateId;

    @QueryProjection
    public TestUUIDGenerateHelperProjection(String patientTestDetailId, String departmentId, String sampleId,
                                            String patientTestId, Boolean reportGroup, String uniqueId, String templateId) {
        this.patientTestDetailId = patientTestDetailId;
        this.departmentId = departmentId;
        this.sampleId = sampleId;
        this.patientTestId = patientTestId;
        this.reportGroup = reportGroup;
        this.uniqueId = uniqueId;
        this.templateId = templateId;
    }
}
