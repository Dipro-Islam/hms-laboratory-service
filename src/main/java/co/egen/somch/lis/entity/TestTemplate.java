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

@Entity
@Table(name = "lis_test_template",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_lis_test_template_template_name",
                        columnNames = {"template_name"})
        })
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class TestTemplate extends Auditable  {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "template_name")
    private String templateName;     //subTemplateName

    @Column(name = "template_description")
    private String templateDescription; //subTemplateDescription
//
//    @Column(name = "result_entry_form")
//    private String resultEntryForm;  //todo remove
//
//    @Column(name = "report_print_file")
//    private String reportPrintFile;//todo remove

    @Column(name = "report_title")
    private String reportTitle;  //subTemplateTitle

//    @Column(name = "test_method")
//    private String testMethod; //todo remove
//
//    @Column(name = "interpretation")
//    private String interpretation;//todo remove
//
//    @Column(name = "report_comment")
//    private String reportComment; //todo remove

    @Column(name = "parent_id")
    private String parentId;  //templateEnumKey

    @OneToMany(mappedBy = "testTemplate", fetch = FetchType.LAZY)
    private List<TestItem> testItemList;

}
