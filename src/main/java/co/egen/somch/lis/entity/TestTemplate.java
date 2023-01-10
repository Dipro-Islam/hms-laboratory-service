package co.egen.somch.lis.entity;

import co.egen.somch.lis.enums.ReportTemplateEnum;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import java.util.List;

@Entity
@Table(name = "lis_test_template", uniqueConstraints = {  @UniqueConstraint(name = "uk_lis_test_template_template_name",
                        columnNames = {"template_name"})   })
@Data
@NoArgsConstructor
@Accessors(chain = true)
// Similar TestItem is one TestTemplate to print together in one report
public class TestTemplate extends Auditable  {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "template_name")
    private String templateName;

    @Column(name = "template_description")
    private String templateDescription;

    @Column(name = "report_title")
    private String reportTitle;

    @Enumerated(EnumType.STRING)
    @Column(name = "report_template_enum_key", nullable = false)
    private ReportTemplateEnum reportTemplateEnumKey; // this is ReportTemplateEnum=>key

    @OneToMany(mappedBy = "testTemplate", fetch = FetchType.LAZY)
    private List<TestItem> testItemList;

}
