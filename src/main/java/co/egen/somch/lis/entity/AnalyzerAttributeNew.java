package co.egen.somch.lis.entity;

import lombok.Getter;
import lombok.Setter;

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
@Entity
@Table(name = "lis_analyzer_attribute_new")
public class AnalyzerAttributeNew extends Auditable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private String id;

    @Column(name = "analyzer_attribute_uid")
    private String analyzerAttributeUid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_attribute_no", nullable = true, foreignKey = @ForeignKey(name = "fk_lis_test_item_attribute_id"))
    private TestItemAttribute testItemAttribute;

    @Column(name = "test_attribute_no", insertable = false, updatable = false)
    private String testItemAttributeId; // foreign key test item attribute id

    @Column(name = "analyzer_no")
    private String analyzerNo;

    @Column(name = "machine_attribute")
    private String machineAttribute;

    @Column(name = "panel_attribute")
    private String panelAttribute;

    @Column(name = "normal_result")
    private String normalResult;

    @Column(name = "measurement_unit")
    private String measurementUnit;

    @Column(name = "analyzer_name")
    private String analyzerName;
}