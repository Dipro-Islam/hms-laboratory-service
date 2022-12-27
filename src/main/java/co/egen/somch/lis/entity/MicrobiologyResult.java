package co.egen.somch.lis.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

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

    @ManyToOne
    @JoinColumn(name = "growth_no_growth_method")
    private MicrobiologyMiscSetup growthNoGrowthMethod;

    @ManyToOne
    @JoinColumn(name = "incubation")
    private MicrobiologyMiscSetup incubation;

    @ManyToOne
    @JoinColumn(name = "growth_no_growth_text")
    private MicrobiologyMiscSetup growthNoGrowthText;

    //todo fix typo error organism
    @ManyToOne
    @JoinColumn(name = "growth_show_a")
    private MicrobiologyMiscSetup organsimA;

    @ManyToOne
    @JoinColumn(name = "growth_unit_a")
    private MicrobiologyMiscSetup organsimUnitA;

    @ManyToOne
    @JoinColumn(name = "growth_show_b")
    private MicrobiologyMiscSetup organsimB;

    @ManyToOne
    @JoinColumn(name = "growth_unit_b")
    private MicrobiologyMiscSetup organsimUnitB;

    @ManyToOne
    @JoinColumn(name = "growth_show_c")
    private MicrobiologyMiscSetup organsimC;

    @ManyToOne
    @JoinColumn(name = "growth_unit_c")
    private MicrobiologyMiscSetup organsimUnitC;

    @ManyToOne
    @JoinColumn(name = "patient_test_detail_id", nullable = false)
    private PatientTestDetail patientTestDetail;

}
