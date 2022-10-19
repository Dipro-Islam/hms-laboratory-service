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
    private String organsimA;
    private String organsimUnitA;
    private String organsimB;
    private String organsimUnitB;
    private String organsimC;
    private String organsimUnitC;

    @QueryProjection
    public MicrobiologyReportProjection(String id, String growthNoGrowthMethod, String incubation, String growthNoGrowthText, String organsimA, String organsimUnitA, String organsimB, String organsimUnitB, String organsimC, String organsimUnitC) {
        this.id = id;
        this.growthNoGrowthMethod = growthNoGrowthMethod;
        this.incubation = incubation;
        this.growthNoGrowthText = growthNoGrowthText;
        this.organsimA = organsimA;
        this.organsimUnitA = organsimUnitA;
        this.organsimB = organsimB;
        this.organsimUnitB = organsimUnitB;
        this.organsimC = organsimC;
        this.organsimUnitC = organsimUnitC;
    }
}
