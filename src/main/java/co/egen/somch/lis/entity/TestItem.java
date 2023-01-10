package co.egen.somch.lis.entity;

import co.egen.somch.lis.enums.ReportTemplateEnum;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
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
@Table(name = "lis_test_item", uniqueConstraints = { @UniqueConstraint(name = "uk_lis_test_item_item_name_test_item_code",
        columnNames = {"name", "code"})  })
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

    @Column(name = "code")
    private String code;

    @Column(name = "rate")
    private Double rate;

    @Column(name = "name")
    private String name;

    @Column(name = "department_id")
    private String departmentId;

    @Column(name = "department_name")
    private String departmentName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_test_item_sample_id"))
    private TestSample testSample;

    @Column(name = "sample_id", insertable = false, updatable = false)
    private String sampleId;

    @Column(name = "sample_name", insertable = false, updatable = false)
    private String sampleName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_container_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_lis_test_item_sample_container_id"))
    private TestSampleContainer testSampleContainer;

    @Column(name = "sample_container_id", insertable = false, updatable = false)
    private String sampleContainerId;

    @Column(name = "sample_container_name", insertable = false, updatable = false)
    private String sampleContainerName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_template_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_lis_test_item_template_id"))
    private TestTemplate testTemplate;

    @Column(name = "test_template_id", insertable = false, updatable = false)
    private String testTemplateId;

    @Column(name = "test_template_name")
    private String testTemplateName;

    @Enumerated(EnumType.STRING)
    @Column(name = "report_template_enum_key")
    private ReportTemplateEnum reportTemplateEnumKey;

    @Column(name = "normal_report_time")
    private Integer normalReportTime;

    @Column(name = "urgent_report_time")
    private Integer urgentReportTime;

    @Column(name = "report_group")
    private Integer reportGroup;    //0 => no group; 1 => in group

    @Column(name = "pathology_ind")
    private Integer pathologyInd;

    @Column(name = "laboratory_ind")
    private Integer laboratoryInd;

    @Column(name = "blood_bank_ind")
    private Integer bloodBankInd;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<TestItemAttribute> testItemAttributeList;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<PatientTestDetail> patientTestDetailList;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<PatientTestResult> patientTestResultList;

    //todo remove use from radiology
    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<ReportTemplate> reportTemplateList;

}
