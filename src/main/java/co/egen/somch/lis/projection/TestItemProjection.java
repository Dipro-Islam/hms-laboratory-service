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

public class TestItemProjection {
    private String id;

    private String itemId;

    private String code;

    private String name;

    private String departmentId;

    private String departmentName;

    private Double rate;

    private String sampleId;

    private String sampleContainerId;

    private String testTemplateId;

    private Integer normalReportTime;

    private Integer urgentReportTime;

    private String sampleCollectionNote;

    private Boolean enabled;

    private Integer pathologyInd;

    private Integer laboratoryInd;

    private Integer bloodBankInd;

    private String testSampleName;
    private String templateName;
    private String testSampleContainerName;

    @QueryProjection
    public TestItemProjection(String itemId, String code, String name, String departmentId, String departmentName, Double rate,
                              String sampleId, String sampleContainerId,
                              String testTemplateId, Integer normalReportTime, Integer urgentReportTime,
                              String sampleCollectionNote, Boolean enabled, Integer pathologyInd, Integer laboratoryInd, Integer bloodBankInd,
                              String testSampleName, String templateName, String testSampleContainerName) {
        this.itemId = itemId;
        this.code = code;
        this.name = name;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.rate = rate;
        this.sampleId = sampleId;
        this.sampleContainerId = sampleContainerId;
        this.testTemplateId = testTemplateId;
        this.normalReportTime = normalReportTime;
        this.urgentReportTime = urgentReportTime;
        this.sampleCollectionNote = sampleCollectionNote;
        this.enabled = enabled;
        this.pathologyInd = pathologyInd;
        this.laboratoryInd = laboratoryInd;
        this.bloodBankInd = bloodBankInd;
        this.testSampleName = testSampleName;
        this.templateName = templateName;
        this.testSampleContainerName = testSampleContainerName;
    }

    @QueryProjection
    public TestItemProjection(String id, String itemId, String code, String name, String departmentId, String departmentName,
                              Double rate, String sampleId, String sampleContainerId,
                              String testTemplateId, Integer normalReportTime, Integer urgentReportTime,
                              String sampleCollectionNote, Boolean enabled,
                              Integer pathologyInd, Integer laboratoryInd, Integer bloodBankInd,
                              String testSampleName, String templateName, String testSampleContainerName) {
        this.id = id;
        this.itemId = itemId;
        this.code = code;
        this.name = name;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.rate = rate;
        this.sampleId = sampleId;
        this.sampleContainerId = sampleContainerId;
        this.testTemplateId = testTemplateId;
        this.normalReportTime = normalReportTime;
        this.urgentReportTime = urgentReportTime;
        this.sampleCollectionNote = sampleCollectionNote;
        this.enabled = enabled;
        this.pathologyInd = pathologyInd;
        this.laboratoryInd = laboratoryInd;
        this.bloodBankInd = bloodBankInd;
        this.testSampleName = testSampleName;
        this.templateName = templateName;
        this.testSampleContainerName = testSampleContainerName;
    }
}
