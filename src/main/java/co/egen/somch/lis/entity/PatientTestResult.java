package co.egen.somch.lis.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "lis_patient_test_result")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class PatientTestResult extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_test_detail_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_patient_test_result_patient_test_detail_id"))
    private PatientTestDetail patientTestDetail;

    @Column(name = "patient_test_detail_id", insertable = false, updatable = false)
    private String patientTestDetailId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_template_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_patient_test_result_test_template_id"))
    private TestTemplate testTemplate;

    @Column(name = "test_template_id", insertable = false, updatable = false)
    private String testTemplateId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_patient_test_result_test_item_id"))
    private TestItem testItem;

    @Column(name = "test_item_id", insertable = false, updatable = false)
    private String testItemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_item_attribute_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_patient_test_result_test_item_attribute_id"))
    private TestItemAttribute testItemAttribute;

    @Column(name = "test_item_attribute_id", insertable = false, updatable = false)
    private String testItemAttributeId;

    @Column(name = "attribute_serial_no")
    private Integer attributeSerialNo;

    @Column(name = "attribute_name")
    private String attributeName;

    @Column(name = "attribute_group_serial_no")
    private Integer attributeGroupSerialNo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attribute_group_id", nullable = true, foreignKey = @ForeignKey(name = "fk_lis_patient_test_result_attribute_group_id"))
    private TestItemAttributeGroup testItemAttributeGroup;

    @Column(name = "attribute_group_id", insertable = false, updatable = false)
    private String attributeGroupId;

    @Column(name = "test_result")
    private String testResult;

    @Column(name = "lis_test_result")
    private String lisTestResult;

    @Column(name = "result_unit")
    private String resultUnit;

    @Column(name = "normal_range")
    private String normalRange;

    @Column(name = "test_method")
    private String testMethod;

    @Column(name = "interpretation")
    private String interpretation;

    @Column(name = "report_comment")
    private String reportComment;

    @Column(name = "show_ind")
    private Integer showInd;

    @Column(name = "hide_result_ind")
    private Integer hideResultInd;

}
