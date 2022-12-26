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
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

// todo first remove duplicate data then do uniqueConstraints
@Entity
@Table(name = "lis_analyzer_attribute",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_lis_analyzer_attribute_analyzer_attribute_name",
                        columnNames = {"analyzer_attribute_name"})
        })
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttribute extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne
    @JoinColumn(name = "analyzer_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_analyzer_attribute_analyzer_id"))
    private Analyzer analyzer;

    @Column(name = "analyzer_id", insertable = false, updatable = false)
    private String analyzerId;

    @Column(name = "analyzer_attribute_code")
    private String analyzerAttributeCode;

    @Column(name = "analyzer_attribute_name")
    private String analyzerAttributeName;

    @Column(name = "result_unit")
    private String resultUnit;

    @Column(name = "normal_range")
    private String normalRange;

    @Column(name = "analyzer_name")
    private String analyzerName;

    @Column(name = "analyzer_no")
    private String analyzerNo;

    @Column(name = "machine_attribute")
    private String machineAttribute;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_attribute_no", nullable = true, foreignKey = @ForeignKey(name = "fk_lis_test_item_attribute_id"))
    private TestItemAttribute testItemAttribute;

    public AnalyzerAttribute(String id) {
        this.id = id;
    }
}
