package co.egen.somch.lis.entity;

import co.egen.somch.lis.enums.LisActionModeEnum;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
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

    @ManyToOne
    @JoinColumn(name = "analyzer_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_analyzer_attribute_analyzer_id"))
    private Analyzer analyzer;

    @Column(name = "analyzer_id", insertable = false, updatable = false)
    private String analyzerId;

    @Column(name = "analyzer_uid")
    private String analyzerUid;

    @Column(name = "analyzer_name")
    private String analyzerName;

    @Column(name = "analyzer_enabled", nullable = false)
    protected Boolean analyzerEnabled = true;

    @Column(name = "analyzer_attribute_uid")
    private String analyzerAttributeUid;

    @Column(name = "analyzer_attribute_name")
    private String analyzerAttributeName;

    @Enumerated(EnumType.STRING)
    @Column(name = "lis_action_mode_enum_key")
    private LisActionModeEnum lisActionModeEnumKey;

    @Column(name = "result_unit")
    private String resultUnit;

    @Column(name = "normal_range")
    private String normalRange;

    @OneToMany(mappedBy = "analyzerAttribute", fetch = FetchType.LAZY)
    private List<AnalyzerAttributeAligning> analyzerAttributeAligningList;
}


