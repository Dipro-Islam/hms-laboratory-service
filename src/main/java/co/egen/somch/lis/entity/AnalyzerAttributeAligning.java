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

@Entity
@Table(name = "lis_analyzer_attribute_aligning")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttributeAligning extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne
    @JoinColumn(name = "analyzer_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_analyzer_attribute_aligning_analyzer_id"))
    private Analyzer analyzer;

    @Column(name = "analyzer_id", insertable = false, updatable = false)
    private String analyzerId;

    @Column(name = "analyzer_uid")
    private String analyzerUid;

    @Column(name = "analyzer_name")
    private String analyzerName;

    @Column(name = "analyzer_enabled", nullable = false)
    protected Boolean analyzerEnabled = true;

    @ManyToOne
    @JoinColumn(name = "analyzer_attribute_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_analyzer_attribute_aligning_analyzer_attribute_id"))
    private AnalyzerAttribute analyzerAttribute;

    @Column(name = "analyzer_attribute_id", insertable = false, updatable = false)
    private String analyzerAttributeId;

    @Column(name = "analyzer_attribute_uid")
    private String analyzerAttributeUid;

    @Column(name = "analyzer_attribute_name")
    private String analyzerAttributeName;

    @Column(name = "analyzer_attribute_enabled", nullable = false)
    protected Boolean analyzerAttributeEnabled = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_analyzer_attribute_aligning_test_item_id"))
    private TestItem testItem;

    @Column(name = "test_item_id", insertable = false, updatable = false)
    private String testItemId;

    @Column(name = "test_item_name")
    private String testItemName;

    @ManyToOne
    @JoinColumn(name = "test_attribute_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_analyzer_attribute_aligning_test_attribute_id"))
    private TestItemAttribute testItemAttribute;

    @Column(name = "test_attribute_id", insertable = false, updatable = false)
    private String testAttributeId;

    @Column(name = "test_attribute_name")
    private String testAttributeName;

}
