package co.egen.somch.lis.projection;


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
    public String organismA;
    public String organismUnitA;
    public String organismB;
    public String organismUnitB;
    public String organismC;
    public String organismUnitC;

    @QueryProjection

    public MicrobiologyReportObjProjection(String patientTestDetailsId, String growthNoGrowthMethod, String incubation, String growthNoGrowthText, String organismA, String organismUnitA, String organismB, String organismUnitB, String organismC, String organismUnitC) {
        this.patientTestDetailsId = patientTestDetailsId;
        this.growthNoGrowthMethod = growthNoGrowthMethod;
        this.incubation = incubation;
        this.growthNoGrowthText = growthNoGrowthText;
        this.organismA = organismA;
        this.organismUnitA = organismUnitA;
        this.organismB = organismB;
        this.organismUnitB = organismUnitB;
        this.organismC = organismC;
        this.organismUnitC = organismUnitC;
    }
}
