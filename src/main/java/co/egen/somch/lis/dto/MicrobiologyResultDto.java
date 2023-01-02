package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.PatientTestDetail;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class MicrobiologyResultDto {
    private String id;
    private MicrobiologyMiscSetupDto growthNoGrowthMethod;
    private MicrobiologyMiscSetupDto incubation;
    private MicrobiologyMiscSetupDto growthNoGrowthText;
    private MicrobiologyMiscSetupDto organismA;
    private MicrobiologyMiscSetupDto organismUnitA;
    private MicrobiologyMiscSetupDto organismB;
    private MicrobiologyMiscSetupDto organismUnitB;
    private MicrobiologyMiscSetupDto organismC;
    private MicrobiologyMiscSetupDto organismUnitC;
    private PatientTestDetail patientTestDetail;
}