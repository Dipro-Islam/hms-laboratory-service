package co.egen.somch.lis.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "lis_patient_test",  uniqueConstraints = {  @UniqueConstraint(name = "uk_lis_patient_test_invoice_ncid",
                        columnNames = {"invoice_ncid"})  })
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PatientTest extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "patient_id")
    private String patientId;   // patient pk uuid

    @Column(name = "patient_ncid")
    private String patientNcId;   // patientRegId

    @Column(name = "patient_name")
    private String patientName;

    @Column(name = "gender_id")
    private String genderId;

    @Column(name = "gender_name")
    private String genderName;

    @Column(name = "dob")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate dob;

    @Column(name = "prescription_id")
    private String prescriptionId;

    @Column(name = "prescription_ncid")
    private String prescriptionNcId;

    @Column(name = "admission_id")
    private String admissionId;

    @Column(name = "admission_ncid")
    private String admissionNcId;

    @Column(name = "invoice_id")
    private String invoiceId;

    @Column(name = "invoice_ncid")
    private String invoiceNcId;

    @Column(name = "invoice_date")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDateTime invoiceDate;

    @Column(name = "contact_no")
    private String contactNo;

    @Column(name = "doctor_id")
    private String doctorId;

    @Column(name = "doctor_name")
    private String doctorName;

    @Column(name = "blood_group_id")
    private String bloodGroupId;

    @Column(name = "blood_group_name")
    private String bloodGroupName;

    @OneToMany(mappedBy = "patientTest", fetch = FetchType.LAZY)
    private List<PatientTestDetail> patientTestDetailList;

    @OneToMany(mappedBy = "patientTest", fetch = FetchType.LAZY)
    private List<SampleCollection> sampleCollectionList;


}
