package co.egen.somch.lis.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import java.util.List;

@Entity
@Table(name = "lis_test_item_attribute_group",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_lis_test_item_attribute_group_attribute_group_name",
                        columnNames = {"attribute_group_name"})
        })
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class TestItemAttributeGroup extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "attribute_group_name")
    private String attributeGroupName;

    @Column(name = "attriroup_sl")
    private Integer attributeGroupSerialNo;

    @OneToMany(mappedBy = "testItemAttributeGroup", fetch = FetchType.LAZY)
    private List<TestItemAttribute> TestItemAttributeList;

    @OneToMany(mappedBy = "testItemAttributeGroup", fetch = FetchType.LAZY)
    private List<PatientTestResult> patientTestResultList;
}
