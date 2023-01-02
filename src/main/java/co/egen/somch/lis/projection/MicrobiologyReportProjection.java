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
public class MicrobiologyReportProjection implements Serializable {
    private String microbiologyReportId;
    private String growthNoGrowthMethod;
    private String incubation;
    private String growthNoGrowthText;
    private String organismA;
    private String organismUnitA;
    private String organismB;
    private String organismUnitB;
    private String organismC;
    private String organismUnitC;

    @QueryProjection
    public MicrobiologyReportProjection(String microbiologyReportId, String growthNoGrowthMethod, String incubation, String growthNoGrowthText, String organismA, String organismUnitA, String organismB, String organismUnitB, String organismC, String organismUnitC) {
        this.microbiologyReportId = microbiologyReportId;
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
