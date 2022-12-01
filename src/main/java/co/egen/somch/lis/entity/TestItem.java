package co.egen.somch.lis.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import java.util.List;

@Entity
@Table(name = "lis_test_item",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_lis_test_item_item_name_test_item_code",
                        columnNames = {"item_name", "test_item_code"})
        })
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class TestItem extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "item_id")
    private String itemId;

    @Column(name = "test_item_code")
    private String testItemCode;

    @Column(name = "department_id")
    private String departmentId;

    @Column(name = "department_name")
    private String departmentName;

    @Column(name = "test_item_rate")
    private Double testItemRate;

    @Column(name = "item_name")
    private String itemName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_test_item_sample_id"))
    private TestSample testSample;

    @Column(name = "sample_id", insertable = false, updatable = false)
    private String sampleId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_container_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_test_item_sample_container_id"))
    private TestSampleContainer testSampleContainer;

    @Column(name = "sample_container_id", insertable = false, updatable = false)
    private String sampleContainerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_template_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_test_item_template_id"))
    private TestTemplate testTemplate;

    @Column(name = "test_template_id", insertable = false, updatable = false)
    private String testTemplateId;

    @Column(name = "normal_report_time")
    private Integer normalReportTime;

    @Column(name = "urgent_report_time")
    private Integer urgentReportTime;

    @Column(name = "sample_collection_note")
    private String sampleCollectionNote;

    @Column(name = "report_group")
    private Integer reportGroup;

    @Column(name = "pathology_ind")
    private Integer pathologyInd;

    @Column(name = "laboratory_ind")
    private Integer laboratoryInd;

    @Column(name = "bloodBank_ind")
    private Integer bloodBankInd;

    @Column(name = "report_type")
    private String reportType;//V=by Value, T=by Text

    @Column(name = "sub_template_id")
    private String subTemplateId;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<TestItemAttribute> testItemAttributeList;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<PatientTestDetail> patientTestDetailList;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<PatientTestResult> patientTestResultList;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<ReportTemplate> reportTemplateList;
}
