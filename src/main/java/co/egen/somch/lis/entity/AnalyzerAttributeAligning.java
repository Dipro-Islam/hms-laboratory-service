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
    @JoinColumn(name = "analyzer_attribute_id", nullable = false)
    private AnalyzerAttribute analyzerAttribute;

    @Column(name = "analyzer_attribute_id", insertable = false, updatable = false)
    private String analyzerAttributeId;

    @ManyToOne
    @JoinColumn(name = "test_attribute_id", nullable = false)
    private TestItemAttribute testItemAttribute;

    @Column(name = "test_attribute_id", insertable = false, updatable = false)
    private String testItemAttributeId;
}
