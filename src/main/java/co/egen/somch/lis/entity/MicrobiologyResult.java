package co.egen.somch.lis.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "lis_microbiology_result")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class MicrobiologyResult extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    //todo check relation
    @ManyToOne
    @JoinColumn(name = "growth_no_growth_method")
    private MicrobiologyMiscSetup growthNoGrowthMethod;

    //todo check relation
    @ManyToOne
    @JoinColumn(name = "incubation")
    private MicrobiologyMiscSetup incubation;

    //todo check relation
    @ManyToOne
    @JoinColumn(name = "growth_no_growth_text")
    private MicrobiologyMiscSetup growthNoGrowthText;

    //todo check relation
    @ManyToOne
    @JoinColumn(name = "growth_show_a")
    private MicrobiologyMiscSetup organismA;

    //todo check relation
    @ManyToOne
    @JoinColumn(name = "growth_unit_a")
    private MicrobiologyMiscSetup organismUnitA;

    //todo check relation
    @ManyToOne
    @JoinColumn(name = "growth_show_b")
    private MicrobiologyMiscSetup organismB;

    @ManyToOne
    @JoinColumn(name = "growth_unit_b")
    private MicrobiologyMiscSetup organismUnitB;

    @ManyToOne
    @JoinColumn(name = "growth_show_c")
    private MicrobiologyMiscSetup organismC;

    @ManyToOne
    @JoinColumn(name = "growth_unit_c")
    private MicrobiologyMiscSetup organismUnitC;

    @ManyToOne
    @JoinColumn(name = "patient_test_detail_id", nullable = false)
    private PatientTestDetail patientTestDetail;

    @Column(name = "patient_test_detail_id", insertable = false, updatable = false)
    private String patientTestDetailId;


}
