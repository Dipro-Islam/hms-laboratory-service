package co.egen.somch.lis.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import java.util.List;

// todo first remove duplicate data then do uniqueConstraints
@Entity
@Table(name = "lis_analyzer", uniqueConstraints = { @UniqueConstraint(name = "uk_lis_test_analyzer_analyzer_name_analyzer_uid",
        columnNames = {"analyzer_name","analyzer_uid"})   })
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class Analyzer extends Auditable {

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
