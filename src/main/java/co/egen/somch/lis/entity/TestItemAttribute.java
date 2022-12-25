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

// todo first remove duplicate data then do uniqueConstraints
@Entity
@Table(name = "lis_test_item_attribute"/*,
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_lis_test_item_attribute_attribute_name",
                        columnNames = {"attribute_name"})
        }*/)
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

    @Column(name = "attribute_serial_no")
    private Integer attributeSerialNo;

    @Column(name = "attribute_name")
    private String attributeName;

    @Column(name = "measurement_unit")
    private String measurementUnit;

    @Column(name = "attribute_group_serial_no")
    private Integer attributeGroupSerialNo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "attribute_group_id", foreignKey = @ForeignKey(name = "fk_lis_test_item_attribute_group_id"))
    private TestItemAttributeGroup testItemAttributeGroup;

    @Column(name = "attribute_group_id", insertable = false, updatable = false)
    private String attributeGroupId;

    @Column(name = "default_value")
    private String defaultValue;

    @Column(name = "result_unit")
    private String resultUnit;

    @Column(name = "normal_range")
    private String normalRange;

    @Column(name = "show_ind")
    private Integer showInd;

    @Column(name = "hide_permanent")
    private Integer hidePermanent;

    @Column(name = "graph_ind")
    private Integer graphInd;

    @Column(name = "group_sequence")
    private Integer groupSequence;

    @OneToMany(mappedBy = "testItemAttribute", fetch = FetchType.LAZY)
    private List<AnalyzerAttributeNew> analyzerAttributeNewList;

    @OneToMany(mappedBy = "testItemAttribute", fetch = FetchType.LAZY)
    private List<TestReferenceValue> testReferenceValueList;

}
