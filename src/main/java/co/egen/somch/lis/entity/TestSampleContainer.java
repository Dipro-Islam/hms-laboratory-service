package co.egen.somch.lis.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "lis_test_sample_container",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_lis_test_sample_container_sample_container_name",
                        columnNames = {"sample_container_name"})
        })
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class TestSampleContainer extends Auditable  {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "sample_container_name")
    private String sampleContainerName;

    @OneToMany(mappedBy = "testSampleContainer", fetch = FetchType.LAZY)
    private List<TestItem> testItemList;

    @OneToMany(mappedBy = "testSampleContainer", fetch = FetchType.LAZY)
    private List<PatientTestDetail> patientTestDetailList;

    @OneToMany(mappedBy = "testSampleContainer", fetch = FetchType.LAZY)
    private List<SampleCollection> sampleCollectionList;
}
