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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "analyzer_attribute_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_analyzer_attribute_map_analyzer_attribute_id"))
    private AnalyzerAttribute analyzerAttribute;

    @Column(name = "analyzer_attribute_id", insertable = false, updatable = false)
    private String analyzerAttributeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_analyzer_attribute_map_test_item_id"))
    private TestItem testItem;

    @Column(name = "test_item_id", insertable = false, updatable = false)
    private String testItemId;
}
