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


    @Column(name = "code")
    private String code;

    @Column(name = "name")
    private String name;

    @Column(name = "rate")
    private Double rate;

    @Column(name = "department_id")
    private String departmentId;

    @Column(name = "department_name")
    private String departmentName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_test_item_sample_id"))
    private TestSample testSample;

    @Column(name = "sample_id", insertable = false, updatable = false)
    private String testSampleId;

    @Column(name = "sample_name")
    private String testSampleName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_container_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_lis_test_item_sample_container_id"))
    private TestSampleContainer testSampleContainer;

    @Column(name = "sample_container_id", insertable = false, updatable = false)
    private String sampleContainerId;

    @Column(name = "sample_container_name")
    private String sampleContainerName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_template_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_lis_test_item_template_id"))
    private TestTemplate testTemplate;

    @Column(name = "test_template_id", insertable = false, updatable = false)
    private String testTemplateId;

    @Column(name = "test_template_name")
    private String testTemplateName;

    @Column(name = "sub_template_id")
    private String subTemplateId;

    @Enumerated(EnumType.STRING)
    @Column(name = "report_template_enum_key")
    private ReportTemplateEnum reportTemplateEnumKey;

    @Column(name = "normal_report_time")
    private Integer normalReportTime;

    @Column(name = "urgent_report_time")
    private Integer urgentReportTime;

    @Column(name = "report_group")
    private Boolean reportGroup;

    @Column(name = "laboratory_ind")
    private Boolean laboratoryInd;

    @Column(name = "pathology_ind")
    private Boolean pathologyInd;

    @Column(name = "blood_bank_ind")
    private Boolean bloodBankInd;

    @Column(name = "serial_no")
    private Long serialNo;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<TestItemAttribute> testItemAttributeList;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<PatientTestDetail> patientTestDetailList;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<PatientTestResult> patientTestResultList;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<ReportTemplate> reportTemplateList;

    @OneToMany(mappedBy = "testItem", fetch = FetchType.LAZY)
    private List<AnalyzerAttributeAligning> analyzerAttributeAligningList;


}
