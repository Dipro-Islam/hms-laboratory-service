package co.egen.somch.lis.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "lis_patient_test_detail")
@Setter
@Getter
@NoArgsConstructor
@Accessors(chain = true)
public class PatientTestDetail extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_test_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_lis_patient_test_detail_patient_test_id"))
    private PatientTest patientTest;

    @Column(name = "patient_test_id", insertable = false, updatable = false)
    private String patientTestId;

    @Column(name = "invoice_detail_id")
    private String invoiceDetailId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_item_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_lis_patient_test_detail_test_item_id"))
    private TestItem testItem;

    @Column(name = "test_item_id", insertable = false, updatable = false)
    private String testItemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_lis_patient_test_detail_sample_id"))
    private TestSample testSample;

    @Column(name = "sample_id", insertable = false, updatable = false)
    private String sampleId;  //todo testSampleId

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_container_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_lis_patient_test_detail_sample_container_id"))
    private TestSampleContainer testSampleContainer;

    @Column(name = "sample_container_id", insertable = false, updatable = false)
    private String sampleContainerId;   //todo testSampleContainerId

    @Column(name = "auto_approved", nullable = false)
    private Boolean autoApproved = true;

    //todo make enum
    //(0=pending, 1=sample_collection, 2=sample_received, 3=result entry, 4=report verified,
    // 5= report finalized, 6= report addendum, 7=report_printed, 8=report_delivered)
    @Column(name = "status")
    private Integer status;  //todo PathologyStatusEnum

    @Column(name = "canceled")
    private Integer canceled;   //todo boolean

    @Column(name = "canceled_by")
    private String canceledBy;   //todo keep id and name  canceledById canceledByName

    @Column(name = "canceled_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime canceledAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_collection_id", nullable = true,
            foreignKey = @ForeignKey(name = "fk_lis_patient_test_detail_sample_collection_id"))
    private SampleCollection sampleCollection;

    @Column(name = "sample_collection_id", insertable = false, updatable = false)
    private String sampleCollectionId;

    @Column(name = "collected_count")
    private Integer collectedCount;

    @Column(name = "collected_by")
    private String collectedBy; //todo keep id and name

    @Column(name = "collected_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime collectedAt;

    @Column(name = "received_by")
    private String receivedBy; //todo keep id and name

    @Column(name = "received_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime receivedAt;

    @Column(name = "prepared_by")
    private String preparedBy; //todo keep id and name

    @Column(name = "prepared_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime preparedAt;

    @Column(name = "verified_by")
    private String verifiedBy; //todo keep id and name

    @Column(name = "verified_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime verifiedAt;

    @Column(name = "finalized_by")
    private String finalizedBy; //todo keep id and name

    @Column(name = "finalized_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finalizedAt;

    @Column(name = "printed_count")
    private Integer printedCount;

    @Column(name = "printed_by")
    private String printedBy; //todo keep id and name

    @Column(name = "printed_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime printedAt;

    @Column(name = "report_received_by")
    private String reportReceivedBy; //todo keep id and name

    @Column(name = "report_received_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime reportReceivedAt;

    @Column(name = "report_delivered_by")
    private String reportDeliveredBy; //todo keep id and name

    @Column(name = "report_delivered_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime reportDeliveredAt;

    @Column(name = "department_id")
    private String departmentId; //todo keep id and name

    @Column(name = "department_ind")
    private String departmentInd;   //todo make it enum  DepartmentTypeEnum

    @Column(name = "urgent_flag")
    private Integer urgentFlag; //todo make boolean

    @OneToMany(mappedBy = "patientTestDetail", fetch = FetchType.LAZY)
    private List<PatientTestResult> patientTestResultList;

    @Column(name = "interpretation")
    private String interpretation;

    @Column(name = "comments_text")
    private String comment;

    @Column(name = "addendum_status")
    private Integer addendumStatus; //todo make boolean

    @Column(name = "report_uid")
    private String reportUUID;  //todo reportNcId

    @Column(name = "generate_type")
    private Integer generateType;  //todo remove

    @Column(name = "report_text")
    @Lob
    private String reportText;

    @Column(name = "prescription_id")
    private String prescriptionId;

    @Column(name = "prescription_ncid")
    private String prescriptionNcId;

    @Column(name = "doctorId")
    private String doctorId;

    @Column(name = "doctor_name")
    private String doctorName;

}
