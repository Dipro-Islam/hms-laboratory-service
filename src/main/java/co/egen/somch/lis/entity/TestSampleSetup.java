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
import java.util.List;

@Entity
@Table(name = "lis_test_sample")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class TestSampleSetup extends Auditable {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "sample_name")
    private String sampleName;

    @OneToMany(mappedBy = "testSampleSetup", fetch = FetchType.LAZY)
    private List<TestItem> testItemList;

    @OneToMany(mappedBy = "testSampleSetup", fetch = FetchType.LAZY)
    private List<PatientTestDetail> patientTestDetailList;

    @OneToMany(mappedBy = "testSampleSetup", fetch = FetchType.LAZY)
    private List<SampleCollection> sampleCollectionList;
}
