package co.egen.somch.lis.dto;

import co.egen.somch.lis.entity.MicrobiologyMiscSetup;
import co.egen.somch.lis.entity.PatientTestDetail;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class MicrobiologyResultSaveDto {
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
}