package co.egen.somch.lis.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Getter
@Setter
@Accessors(chain = true)
@Entity
@Table(name = "lis_s_testreferencevalue")
public class TestReferenceValue extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lis_test_attribute_id", nullable = true, foreignKey = @ForeignKey(name = "fk_lis_test_item_attribute_id"))
    private TestItemAttribute testItemAttribute;

    @Column(name = "lis_test_attribute_id", insertable = false, updatable = false)
    private String testItemAttributeId; // foreign key test item attribute id

    @Column(name = "gender")
    private String gender;

    @Column(name = "ref_group_pk_no")
    private Long refGroupPkNo;

    @Column(name = "normal_result")
    private String normalResult;

    @Column(name = "comparison_operator")
    private String comparisonOperator;

    @Column(name = "low_result")
    private Double lowResult;

    @Column(name = "high_result")
    private Double highResult;

    @Column(name = "low_critical_result")
    private Double lowCriticalResult;

    @Column(name = "high_critical_result")
    private Double highCriticalResult;

    @Column(name = "analyzerdtl_no")
    private Double analyzerdtlNo;

    @Column(name = "low_age_yy")
    private Double lowAgeYy;

    @Column(name = "low_age_mm")
    private Double lowAgeMm;

    @Column(name = "low_age_dd")
    private Double lowAgeDd;

    @Column(name = "high_age_yy")
    private Double highAgeYy;

    @Column(name = "high_age_mm")
    private Double highAgeMm;

    @Column(name = "high_age_dd")
    private Long highAgeDd;
}