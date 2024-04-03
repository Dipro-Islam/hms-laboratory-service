package co.egen.somch.lis.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "lis_patient_test_result")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class PatientTestResult extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "test_result")
  private String testResult;


  @Column(name = "invoice_id")
  private String invoiceId;

  @Column(name = "invoicedtl_id")
  private String invoicedtlId;

  @Column(name = "lab_id")
  private String labId;

  @Column(name = "item_id")
  private Long itemId;

  @Column(name = "analyzer_id")
  private String analyzerId;

  @Column(name = "test_attribute_id")
  private Long testAttributeId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "attribute_group_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_lis_patient_test_result_attribute_group_id"))
  private TestItemAttributeGroup testItemAttributeGroup;

  @Column(name = "attribute_group_id", insertable = false, updatable = false)
  private String testItemAttributeGroupId;

  @Column(name = "attribute_serial_no")
  private Integer attributeSerialNo;

  @Column(name = "attribute_name")
  private String attributeName;

  @Column(name = "machine_attribute")
  private String machineAttribute;

  @Column(name = "report_text")
  @Lob
  private String reportText;

  @Column(name = "result", length = 5000)
  private String result;

  @Column(name = "result1", length = 5000)
  private String result1;

  @Column(name = "result2", length = 5000)
  private String result2;

  @Column(name = "result3", length = 5000)
  private String result3;

  @Column(name = "test_result_at")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime testResultDate;

  @Column(name = "test_result_modified_at")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime testResultModifiedDate;

  @Column(name = "comments")
  private String comments;

  @Column(name = "note")
  private String note;

  @Column(name = "interpretation")
  private String interpretation;

  @Column(name = "plain_text")
  private String plainText;

  @Column(name = "unit")
  private String unit;

  @Column(name = "test_group_id")
  private String testGroupId;

  @Column(name = "group_txt")
  private String groupTxt;

  @Column(name = "referencevalue_id")
  private String referencevalueId;

  @Column(name = "referencevalue")
  private String referencevalue;

  @Column(name = "test_method")
  private String testMethod;

  @Column(name = "show_in_rep")
  private Integer showInRep;

  @Column(name = "show_ind")
  private Boolean showInd;

  @Column(name = "result_type")
  private Integer resultType;

  @Column(name = "machine_int")
  private Integer machineInt;

  @Column(name = "machine_val_arrived")
  private Integer machineValArrived;

  @Column(name = "original_result")
  private String originalResult;

  @Column(name = "factor_value")
  private String factorValue;

  @Column(name = "attribute_group_serial_no")
  private Integer attributeGroupSerialNo;

  @Column(name = "repeat_request_ind")
  private Integer repeatRequestInd;

  @Column(name = "repeat_done_ind")
  private Integer repeatDoneInd;

  @Column(name = "repeat_qty")
  private Double repeatQty;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "patient_test_detail_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_lis_patient_test_result_patient_test_detail_id"))
  private PatientTestDetail patientTestDetail;

  @Column(name = "patient_test_detail_id", insertable = false, updatable = false)
  private String patientTestDetailId;

  @Column(name = "normal_range")
  private String normalRange;

  //todo need to add testItemAttribute foreign key
  @Column(name = "test_item_attribute_id")
  private String testItemAttributeId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "test_item_id", nullable = false, foreignKey = @ForeignKey(name = "fk_lis_patient_test_result_test_item_id"))
  private TestItem testItem;

  @Column(name = "test_item_id", insertable = false, updatable = false)
  private String testItemId;

  @Column(name = "test_template_id")
  private String testTemplateId;


}