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

    @Column(name = "department_id")
    private String departmentId;

    @Column(name = "department_name")
    private String departmentName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_sample_container_id", nullable = false)
    private TestSampleContainer testSampleContainer;

    @Column(name = "test_sample_container_id", insertable = false, updatable = false)
    private String testSampleContainerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_test_id", nullable = false)
    private PatientTest patientTest;

    @Column(name = "patient_test_id", insertable = false, updatable = false)
    private String patientTestId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "test_sample_id", nullable = false)
    private TestSample testSample;

    @Column(name = "test_sample_id", insertable = false, updatable = false)
    private String testSampleId;

    @OneToMany(mappedBy = "sampleCollection", fetch = FetchType.LAZY)
    private List<PatientTestDetail> patientTestDetailList;

}
