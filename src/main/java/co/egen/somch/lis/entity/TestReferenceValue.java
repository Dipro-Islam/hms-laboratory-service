package co.egen.somch.lis.entity;

import lombok.Getter;
import lombok.Setter;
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
import javax.persistence.Table;

@Getter
@Setter
@Accessors(chain = true)
@Entity
//todo change table name
@Table(name = "lis_s_testreferencevalue")
public class TestReferenceValue extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lis_test_attribute_id", nullable = true,
      foreignKey = @ForeignKey(name = "fk_lis_test_item_attribute_id"))
    private TestItemAttribute testItemAttribute;

    @Column(name = "lis_test_attribute_id", insertable = false, updatable = false)
    private String testItemAttributeId; // foreign key test item attribute id

    @Column(name = "gender")
    private String gender;

    @Column(name = "age_group")
    private String ageGroup;

    @Column(name = "ref_group_pk_no")
    private Long refGroupPkNo;

    @Column(name = "normal_result")
    private String normalResult;

    @Column(name = "comparison_operator")
    private String comparisonOperator; //cmp

    @Column(name = "low_result")
    private Double lowResult; //normal range

    @Column(name = "high_result")
    private Double highResult; // normal range

    @Column(name = "low_critical_result")
    private Double lowCriticalResult; // critical range

    @Column(name = "high_critical_result")
    private Double highCriticalResult; // critical range

    @Column(name = "analyzerdtl_no")
    private Double analyzerdtlNo;   //todo what is this

    @Column(name = "low_age_yy")
    private Integer lowAgeYy; //yy

    @Column(name = "low_age_mm")
    private Integer lowAgeMm; //mm

    @Column(name = "low_age_dd")
    private Integer lowAgeDd; //dd

    @Column(name = "high_age_yy")
    private Integer highAgeYy;

    @Column(name = "high_age_mm")
    private Integer highAgeMm;

    @Column(name = "high_age_dd")
    private Integer highAgeDd;

}