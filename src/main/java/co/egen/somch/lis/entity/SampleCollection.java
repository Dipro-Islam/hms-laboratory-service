package co.egen.somch.lis.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.ForeignKey;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.util.List;

@Entity
@Table(name = "lis_sample_collection")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class SampleCollection extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "barcode_uid", unique = true)
    private String barcodeUid;  //lab id

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_id", nullable = false,
      foreignKey = @ForeignKey(name = "fk_lis_sample_collection_sample_id"))
    private TestSample testSample;

    @Column(name = "sample_id", insertable = false, updatable = false)
    private String sampleId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sample_container_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_lis_sample_collection_sample_container_id"))
    private TestSampleContainer testSampleContainer;

    @Column(name = "sample_container_id", insertable = false, updatable = false)
    private String sampleContainerId;

    @OneToMany(mappedBy = "sampleCollection", fetch = FetchType.LAZY)
    private List<PatientTestDetail> patientTestDetailList;

    @Column(name = "department_id")
    private String departmentId;  //todo add department name

    @Column(name = "invoice_id")
    private String invoiceId;  //todo add invoice nc id

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_test_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_ris_patient_test_detail_patient_test_id"))
    private PatientTest patientTest;

    @Column(name = "patient_test_id", insertable = false, updatable = false)
    private String patientTestId;

}
