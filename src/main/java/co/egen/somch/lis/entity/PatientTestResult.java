package co.egen.somch.lis.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "lis_patient_test_result2")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class PatientTestResult extends Auditable {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "testresult_uid", length = 200)
    private String testresultUid;

    @Column(name = "pathinvoicedtl_id")
    private String pathinvoicedtlId;

    @Column(name = "invoice_id")
    private String invoiceId;

    @Column(name = "invoicedtl_id")
    private Long invoicedtlId;

    @Column(name = "lab_id", length = 200)
    private String labId;

    @Column(name = "item_id")
    private Long itemId;

    @Column(name = "analyzer_id")
    private Long analyzerId;

    @Column(name = "test_attribute_id")
    private Long testAttributeId;

    @Column(name = "attribute_serial_no")
    private Integer attributeSerialNo;

    @Column(name = "attribute_name", length = 4000)
    private String attributeName;

    @Column(name = "machine_attribute", length = 4000)
    private String machineAttribute;

    @Column(name = "analyzer_desc", length = 4000)
    private String analyzerDesc;

    @Column(name = "result", length = 4000)
    private String result;

    @Column(name = "result1", length = 4000)
    private String result1;

    @Column(name = "result2", length = 4000)
    private String result2;

    @Column(name = "result3", length = 4000)
    private String result3;

    @Column(name = "comments", length = 4000)
    private String comments;

    @Column(name = "note", length = 4000)
    private String note;

    @Column(name = "interpretation", length = 4000)
    private String interpretation;

    @Column(name = "plain_text", length = 4000)
    private String plainText;

    @Column(name = "unit", length = 4000)
    private String unit;

    @Column(name = "test_group_id")
    private String testGroupId;

    @Column(name = "group_txt", length = 4000)
    private String groupTxt;

    @Column(name = "referencevalue_id")
    private String referencevalueId;

    @Column(name = "referencevalue", length = 4000)
    private String referencevalue;

    @Column(name = "test_method", length = 4000)
    private String testMethod;

    @Column(name = "show_in_rep")
    private Integer showInRep;

    @Column(name = "result_type")
    private Integer resultType;

    @Column(name = "machine_int")
    private Integer machineInt;

    @Column(name = "machine_val_arrived")
    private Integer machineValArrived;

    @Column(name = "mac_res_arr_on")
    private Instant macResArrOn;

    @Column(name = "mac_res_done", length = 4000)
    private String macResDone;

    @Column(name = "original_result", length = 4000)
    private String originalResult;

    @Column(name = "factor_value", length = 4000)
    private String factorValue;

    @Column(name = "group_serial_no")
    private Integer groupSerialNo;

    @Column(name = "stamp_id")
    private String stampId;

    @Column(name = "analyzerdtl_id")
    private String analyzerdtlId;

    @Column(name = "repeat_request_ind")
    private Integer repeatRequestInd;

    @Column(name = "repeat_done_ind")
    private Integer repeatDoneInd;

    @Column(name = "repeat_qty")
    private Double repeatQty;

    @Column(name = "patient_test_detail_id")
    private String patientTestDetailId;


}