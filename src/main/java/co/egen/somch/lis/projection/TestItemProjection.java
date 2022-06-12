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

    private String testItemCode;

    private String itemName;

    private String departmentId;

    private String departmentName;

    private Double testItemRate;

    private String testSampleName;

    private String sampleId;

    private String testSampleContainerName;

    private String sampleContainerId;

    private String testTemplateName;

    private String testTemplateId;

    private Integer normalReportTime;

    private Integer urgentReportTime;

    private String sampleCollectionNote;

    private Boolean enabled;

    @QueryProjection
    public TestItemProjection(String itemId, String testItemCode, String itemName, String departmentId, String departmentName, Double testItemRate, String testSampleName, String sampleId, String testSampleContainerName, String sampleContainerId, String testTemplateName, String testTemplateId, Integer normalReportTime, Integer urgentReportTime, String sampleCollectionNote, Boolean enabled) {
        this.itemId = itemId;
        this.testItemCode = testItemCode;
        this.itemName = itemName;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.testItemRate = testItemRate;
        this.testSampleName = testSampleName;
        this.sampleId = sampleId;
        this.testSampleContainerName = testSampleContainerName;
        this.sampleContainerId = sampleContainerId;
        this.testTemplateName = testTemplateName;
        this.testTemplateId = testTemplateId;
        this.normalReportTime = normalReportTime;
        this.urgentReportTime = urgentReportTime;
        this.sampleCollectionNote = sampleCollectionNote;
        this.enabled = enabled;
    }

    @QueryProjection
    public TestItemProjection(String id, String itemId, String testItemCode, String itemName, String departmentId, String departmentName, Double testItemRate, String testSampleName, String sampleId, String testSampleContainerName, String sampleContainerId, String testTemplateName, String testTemplateId, Integer normalReportTime, Integer urgentReportTime, String sampleCollectionNote, Boolean enabled) {
        this.id = id;
        this.itemId = itemId;
        this.testItemCode = testItemCode;
        this.itemName = itemName;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.testItemRate = testItemRate;
        this.testSampleName = testSampleName;
        this.sampleId = sampleId;
        this.testSampleContainerName = testSampleContainerName;
        this.sampleContainerId = sampleContainerId;
        this.testTemplateName = testTemplateName;
        this.testTemplateId = testTemplateId;
        this.normalReportTime = normalReportTime;
        this.urgentReportTime = urgentReportTime;
        this.sampleCollectionNote = sampleCollectionNote;
        this.enabled = enabled;
    }
}
