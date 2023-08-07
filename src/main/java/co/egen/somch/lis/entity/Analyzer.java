package co.egen.somch.lis.entity;


import co.egen.somch.lis.enums.LisInterfaceEnum;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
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

    @Enumerated(EnumType.STRING)
    @Column(name = "lis_interface_enum_key")
    private LisInterfaceEnum lisInterfaceEnumKey;

    @OneToMany(mappedBy = "analyzer", fetch = FetchType.LAZY)
    private List<AnalyzerAttribute> analyzerAttributeList;

    @OneToMany(mappedBy = "analyzer", fetch = FetchType.LAZY)
    private List<AnalyzerAttributeAligning> analyzerAttributeAligningList;

}
