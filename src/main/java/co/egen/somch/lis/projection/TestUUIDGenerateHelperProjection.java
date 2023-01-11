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
    private String patientTestDetailDepartmentId;
    private String patientTestDetailPatientTestId;
    private String patientTestDetailReportNcId;
    private String testItemId;
    private String testItemSampleId;
    private Boolean testItemReportGroup;
    private String testItemTestTemplateId;

    @QueryProjection
    public TestUUIDGenerateHelperProjection(String patientTestDetailId, String patientTestDetailDepartmentId,
                                            String patientTestDetailPatientTestId, String patientTestDetailReportNcId,
                                            String testItemId, String testItemSampleId, Boolean testItemReportGroup, String testItemTestTemplateId) {
        this.patientTestDetailId = patientTestDetailId;
        this.patientTestDetailDepartmentId = patientTestDetailDepartmentId;
        this.patientTestDetailPatientTestId = patientTestDetailPatientTestId;
        this.patientTestDetailReportNcId = patientTestDetailReportNcId;
        this.testItemId = testItemId;
        this.testItemSampleId = testItemSampleId;
        this.testItemReportGroup = testItemReportGroup;
        this.testItemTestTemplateId = testItemTestTemplateId;
    }
}
