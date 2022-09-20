package co.egen.somch.lis.projection;


import co.egen.somch.lis.entity.MicrobiologyMiscSetup;
import com.querydsl.core.annotations.QueryProjection;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Getter
@Setter
@Accessors(chain = true)
@EqualsAndHashCode(of = {"id"})
@NoArgsConstructor
public class MicrobiologyReportObjProjection implements Serializable {
    public String patientTestDetailsId;
    public String growthNoGrowthMethod;
    public String incubation;
    public String growthNoGrowthText;
    public String growthShowA;
    public String growthUnitA;
    public String growthShowB;
    public String growthUnitB;
    public String growthShowC;
    public String growthUnitC;

    @QueryProjection

    public MicrobiologyReportObjProjection(String patientTestDetailsId, String growthNoGrowthMethod, String incubation, String growthNoGrowthText, String growthShowA, String growthUnitA, String growthShowB, String growthUnitB, String growthShowC, String growthUnitC) {
        this.patientTestDetailsId = patientTestDetailsId;
        this.growthNoGrowthMethod = growthNoGrowthMethod;
        this.incubation = incubation;
        this.growthNoGrowthText = growthNoGrowthText;
        this.growthShowA = growthShowA;
        this.growthUnitA = growthUnitA;
        this.growthShowB = growthShowB;
        this.growthUnitB = growthUnitB;
        this.growthShowC = growthShowC;
        this.growthUnitC = growthUnitC;
    }
}
