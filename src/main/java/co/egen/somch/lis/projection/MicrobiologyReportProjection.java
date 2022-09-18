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
    private String id;
    private String growthNoGrowthMethod;
    private String incubation;
    private String growthNoGrowthText;
    private String growthShowA;
    private String growthUnitA;
    private String growthShowB;
    private String growthUnitB;
    private String growthShowC;
    private String growthUnitC;

    @QueryProjection
    public MicrobiologyReportProjection(String id, String growthNoGrowthMethod, String incubation, String growthNoGrowthText, String growthShowA, String growthUnitA, String growthShowB, String growthUnitB, String growthShowC, String growthUnitC) {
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
    }
}
