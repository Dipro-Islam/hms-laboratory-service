package co.egen.somch.lis.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "lis_analyzer")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class Analyzer extends Auditable  {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "analyzer_uid")
    private String analyzerUid;

    @Column(name = "analyzer_name")
    private String analyzerName;

    //(0=by test name, 1=by test code)
    @Column(name = "lis_interface")
    private Integer lisInterface;

    @OneToMany(mappedBy = "analyzer", fetch = FetchType.LAZY)
    private List<AnalyzerAttribute> analyzerAttributeList;
}
