package co.egen.somch.lis.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class MicrobiologyReportObjDto {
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
}
