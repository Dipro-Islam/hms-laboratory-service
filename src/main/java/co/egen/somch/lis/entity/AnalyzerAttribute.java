package co.egen.somch.lis.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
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
import java.util.List;

@Entity
@Table(name = "lis_analyzer_attribute")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class AnalyzerAttribute extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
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

    @OneToMany(mappedBy = "analyzerAttribute", fetch = FetchType.LAZY)
    private List<AnalyzerAttributeAligning> analyzerAttributeAligningList;

    public AnalyzerAttribute(String id) {

        this.id = id;
    }
}
