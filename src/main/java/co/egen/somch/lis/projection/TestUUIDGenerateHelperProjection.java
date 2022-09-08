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

public class TestUUIDGenerateHelperProjection {

    private String patientTestDetailId;
    private String departmentId;

    private String testTemplateId;

    private String sampleId;

    private String patientTestId;

    private Integer reportGroup;

    private String uniqueId;

    private String subTemplateId;

    @QueryProjection
    public TestUUIDGenerateHelperProjection(String patientTestDetailId, String departmentId, String testTemplateId, String sampleId, String patientTestId, Integer reportGroup, String uniqueId, String subTemplateId) {
        this.patientTestDetailId = patientTestDetailId;
        this.departmentId = departmentId;
        this.testTemplateId = testTemplateId;
        this.sampleId = sampleId;
        this.patientTestId = patientTestId;
        this.reportGroup = reportGroup;
        this.uniqueId = uniqueId;
        this.subTemplateId = subTemplateId;
    }
}
