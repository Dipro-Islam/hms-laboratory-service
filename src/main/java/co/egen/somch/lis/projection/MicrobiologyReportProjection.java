package co.egen.somch.lis.projection;


import co.egen.somch.lis.entity.MicrobiologyMiscSetup;
import co.egen.somch.lis.entity.PatientTestDetail;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class MicrobiologyReportProjection {
    private String id;
    private MicrobiologyMiscSetup growthNoGrowthMethod;
    private MicrobiologyMiscSetup incubation;
    private MicrobiologyMiscSetup growthNoGrowthText;
    private MicrobiologyMiscSetup growthShowA;
    private MicrobiologyMiscSetup growthUnitA;
    private MicrobiologyMiscSetup growthShowB;
    private MicrobiologyMiscSetup growthUnitB;
    private MicrobiologyMiscSetup growthShowC;
    private MicrobiologyMiscSetup growthUnitC;
    private PatientTestDetail patientTestDetail;

    @QueryProjection
    public MicrobiologyReportProjection(String id, MicrobiologyMiscSetup growthNoGrowthMethod, MicrobiologyMiscSetup incubation, MicrobiologyMiscSetup growthNoGrowthText, MicrobiologyMiscSetup growthShowA, MicrobiologyMiscSetup growthUnitA, MicrobiologyMiscSetup growthShowB, MicrobiologyMiscSetup growthUnitB, MicrobiologyMiscSetup growthShowC, MicrobiologyMiscSetup growthUnitC, PatientTestDetail patientTestDetail) {
        this.id = id;
        this.growthNoGrowthMethod = growthNoGrowthMethod;
        this.incubation = incubation;
        this.growthNoGrowthText = growthNoGrowthText;
        this.growthShowA = growthShowA;
        this.growthUnitA = growthUnitA;
        this.growthShowB = growthShowB;
        this.growthUnitB = growthUnitB;
        this.growthShowC = growthShowC;
        this.growthUnitC = growthUnitC;
        this.patientTestDetail = patientTestDetail;
    }
}
