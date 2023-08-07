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
@Table(name = "lis_test_item_attribute",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_lis_test_item_attribute_attribute_name_test_item_id",
                        columnNames = {"attribute_name","test_item_id"})
        })
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class TestItemAttribute extends Auditable{

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_test_item_attribute_test_item_id"))
    private TestItem testItem;

    @Column(name = "test_item_id", insertable = false, updatable = false)
    private String testItemId;

    @Column(name = "test_item_name")
    private String testItemName;

    @Column(name = "attribute_serial_no")
    private Integer attributeSerialNo;

    @Column(name = "attribute_name")
    private String attributeName;

    @Column(name = "measurement_unit")
    private String measurementUnit;

    @Column(name = "attribute_group_serial_no")
    private Integer attributeGroupSerialNo; // todo remove if not used

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_item_attribute_group_id", foreignKey = @ForeignKey(name = "fk_lis_test_item_attribute_group_id"))
    private TestItemAttributeGroup testItemAttributeGroup;

    @Column(name = "test_item_attribute_group_id", insertable = false, updatable = false)
    private String testItemAttributeGroupId;

    @Column(name = "default_value")
    private String defaultValue; // todo remove if not used

    @Column(name = "result_unit")
    private String resultUnit; // todo remove if not used

    @Column(name = "normal_range")
    private String normalRange; //todo need to remove

    @Column(name = "show_ind")
    private Boolean showInd;

    @Column(name = "group_ind")
    private Boolean groupInd;

    @Column(name = "group_sequence")
    private Integer groupSequence;

    @OneToMany(mappedBy = "testItemAttribute", fetch = FetchType.LAZY)
    private List<TestReferenceValue> testReferenceValueList;

    @OneToMany(mappedBy = "testItemAttribute", fetch = FetchType.LAZY)
    private List<AnalyzerAttributeAligning> analyzerAttributeAligningList;

}
