package co.egen.somch.lis.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Getter
@Setter
@Entity
@Table(name = "lis_analyzer_attribute_new")
public class AnalyzerAttributeNew {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private String id;

    @Column(name = "analyzer_attribute_uid", length = 50)
    private String analyzerAttributeUid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_attribute_no", nullable = true, foreignKey = @ForeignKey(name = "fk_lis_test_item_attribute_id"))
    private TestItemAttribute testItemAttribute;

    @Column(name = "test_attribute_no")
    private String testItemAttributeId; // foreign key test item attribute id

    @Column(name = "analyzer_no")
    private String analyzerNo;

    @Column(name = "machine_attribute", length = 100)
    private String machineAttribute;

    @Column(name = "panel_attribute", length = 100)
    private String panelAttribute;

    @Column(name = "normal_result", length = 500)
    private String normalResult;

    @Column(name = "measurement_unit", length = 50)
    private String measurementUnit;

    @Column(name = "analyzer_name", length = 200)
    private String analyzerName;
}