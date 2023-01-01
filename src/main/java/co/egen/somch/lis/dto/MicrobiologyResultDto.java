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
public class MicrobiologyResultDto {
    private String id;
    private MicrobiologyMiscSetup growthNoGrowthMethod; // todo dto
    private MicrobiologyMiscSetup incubation;// todo dto
    private MicrobiologyMiscSetup growthNoGrowthText;// todo dto
    private MicrobiologyMiscSetup organsimA;// todo dto
    private MicrobiologyMiscSetup organsimUnitA;// todo dto
    private MicrobiologyMiscSetup organsimB;// todo dto
    private MicrobiologyMiscSetup organsimUnitB;// todo dto
    private MicrobiologyMiscSetup organsimC;// todo dto
    private MicrobiologyMiscSetup organsimUnitC;// todo dto
    private PatientTestDetail patientTestDetail; // todo dto
}