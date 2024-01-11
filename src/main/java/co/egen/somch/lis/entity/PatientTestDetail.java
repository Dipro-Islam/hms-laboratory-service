package co.egen.somch.lis.entity;

import co.egen.somch.lis.enums.PathologyStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "lis_patient_test_detail")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PatientTestDetail extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "invoice_detail_id")
    private String invoiceDetailId;

    @Column(name = "auto_approved", nullable = false)
    private Boolean autoApproved = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private PathologyStatusEnum status;

    @Column(name = "canceled")
    private Boolean canceled  = Boolean.FALSE;

    @Column(name = "canceled_by")
    private String canceledBy;

    @Column(name = "canceled_by_name")
    private String canceledByName;

    @Column(name = "canceled_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime canceledAt;

    @Column(name = "collected_count")
    private Integer collectedCount;

    @Column(name = "collected_by")
    private String collectedBy;

    @Column(name = "collected_by_name")
    private String collectedByName;

    @Column(name = "collected_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime collectedAt;

    @Column(name = "received_by")
    private String receivedBy;

    @Column(name = "received_by_name")
    private String receivedByName;

    @Column(name = "received_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime receivedAt;

    @Column(name = "prepared_by")
    private String preparedBy;

    @Column(name = "prepared_by_name")
    private String preparedByName;

    @Column(name = "prepared_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime preparedAt;

    @Column(name = "verified_by")
    private String verifiedBy;

    @Column(name = "verified_by_name")
    private String verifiedByName;

    @Column(name = "verified_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime verifiedAt;

    @Column(name = "finalized_by")
    private String finalizedBy;

    @Column(name = "finalized_by_name")
    private String finalizedByName;

    @Column(name = "finalized_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime finalizedAt;

    @Column(name = "printed_count")
    private Integer printedCount;

    @Column(name = "printed_by")
    private String printedBy;

    @Column(name = "printed_by_name")
    private String printedByName;

    @Column(name = "printed_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime printedAt;

    @Column(name = "report_received_by")
    private String reportReceivedBy;

    @Column(name = "report_received_by_name")
    private String reportReceivedByName;

    @Column(name = "report_received_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime reportReceivedAt;

    @Column(name = "report_delivered_by")
    private String reportDeliveredBy;

    @Column(name = "report_delivered_by_name")
    private String reportDeliveredByName;

    @Column(name = "report_delivered_at")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime reportDeliveredAt;

    @Column(name = "department_id")
    private String departmentId;

    @Column(name = "department_name")
    private String departmentName;

//    @Enumerated(EnumType.STRING)
//    @Column(name = "department_type_enum_key")
//    private DepartmentTypeEnum departmentTypeEnumKey;

    @Column(name = "urgent_flag")
    private Boolean urgentFlag = false;

    @Column(name = "interpretation", length = 5000)
    private String interpretation;

    @Column(name = "comments_text", length = 5000)
    private String comment;

    @Column(name = "test_method", length = 5000)
    private String testMethod;

    @Column(name = "addendum_status")
    private Boolean addendumStatus = Boolean.FALSE;

    @Column(name = "report_uid")
    private String reportNcId;

    @Column(name = "report_text")
    @Lob
    @Type(type = "org.hibernate.type.TextType")
    private String reportText;

    @Column(name = "prescription_id")
    private String prescriptionId;

    @Column(name = "prescription_ncid")
    private String prescriptionNcId;

    /*@Column(name = "doctorId")
    private String doctorId;

    @Column(name = "doctor_name")
    private String doctorName;*/

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_test_id", nullable = false)
    private PatientTest patientTest;

    @Column(name = "patient_test_id", insertable = false, updatable = false)
    private String patientTestId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_collection_id")
    private SampleCollection sampleCollection;

    @Column(name = "sample_collection_id", insertable = false, updatable = false)
    private String sampleCollectionId;

    @Column(name = "prescriptionInvestigationId")
    private String prescriptionInvestigationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_item_id", nullable = false)
    private TestItem testItem; //todo check data in db

    @Column(name = "test_item_id", insertable = false, updatable = false)
    private String testItemId;

    @Column(name = "test_item_code", insertable = false, updatable = false)
    private String testItemCode; //todo check data in db

    @Column(name = "test_item_name", insertable = false, updatable = false)
    private String testItemName; //todo check data in db

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_sample_id", nullable = false)
    private TestSample testSample;

    @Column(name = "test_sample_id", insertable = false, updatable = false)
    private String testSampleId;

    @Column(name = "test_sample_name")
    private String testSampleName; //todo check data in db

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_sample_container_id", nullable = false)
    private TestSampleContainer testSampleContainer;

    @Column(name = "test_sample_container_id", insertable = false, updatable = false)
    private String testSampleContainerId;

    @Column(name = "test_sample_container_name")
    private String testSampleContainerName; //todo check data in db

    @Column(name = "donor_registration_id")
    private String donorRegistrationId;

    @Column(name = "donor_registration_name")
    private String donorRegistrationName;

    @Column(name = "prescribed_by_id")
    private String prescribedById;

    @Column(name = "prescribed_by_name")
    private String prescribedByName;

    @OneToMany(mappedBy = "patientTestDetail", fetch = FetchType.LAZY)
    private List<PatientTestResult> patientTestResultList;

}
