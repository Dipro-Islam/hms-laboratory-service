package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.MicrobiologyMiscSetupDto;
import co.egen.somch.lis.dto.MicrobiologyResultDto;
import co.egen.somch.lis.dto.PatientTestDetailDto;
import co.egen.somch.lis.entity.MicrobiologyMiscSetup;
import co.egen.somch.lis.entity.MicrobiologyResult;
import co.egen.somch.lis.entity.PatientTestDetail;

public class MicrobiologyResultTransformService {
    public static MicrobiologyResultDto toMicrobiologyResultSaveDTO(MicrobiologyResult microbiologyResult, MicrobiologyResultDto microbiologyResultDto) {
        return microbiologyResultDto.setId(microbiologyResult.getId())
                .setGrowthNoGrowthMethod(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getGrowthNoGrowthMethod(), new MicrobiologyMiscSetupDto()))
                .setGrowthNoGrowthText(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getGrowthNoGrowthText(), new MicrobiologyMiscSetupDto()))
                .setIncubation(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getIncubation(), new MicrobiologyMiscSetupDto()))
                .setOrganismA(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismA(), new MicrobiologyMiscSetupDto()))
                .setOrganismUnitA(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismUnitA(), new MicrobiologyMiscSetupDto()))
                .setOrganismB(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismB(), new MicrobiologyMiscSetupDto()))
                .setOrganismUnitB(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismUnitB(), new MicrobiologyMiscSetupDto()))
                .setOrganismC(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismC(), new MicrobiologyMiscSetupDto()))
                .setOrganismUnitC(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismUnitC(), new MicrobiologyMiscSetupDto()))
                .setPatientTestDetailDto(PatientTestDetailTransformService.toPatientTestDetailDto(microbiologyResult.getPatientTestDetail(), new PatientTestDetailDto()));
    }

    public static MicrobiologyResultDto toMicrobiologyResultReturnDTO(MicrobiologyResult microbiologyResult, MicrobiologyResultDto microbiologyResultDto) {
        return microbiologyResultDto.setId(microbiologyResult.getId())
                .setGrowthNoGrowthMethod(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getGrowthNoGrowthMethod(), new MicrobiologyMiscSetupDto()))
                .setGrowthNoGrowthText(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getGrowthNoGrowthText(), new MicrobiologyMiscSetupDto()))
                .setIncubation(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getIncubation(), new MicrobiologyMiscSetupDto()))
                .setOrganismA(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismA(), new MicrobiologyMiscSetupDto()))
                .setOrganismUnitA(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismUnitA(), new MicrobiologyMiscSetupDto()))
                .setOrganismB(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismB(), new MicrobiologyMiscSetupDto()))
                .setOrganismUnitB(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismUnitB(), new MicrobiologyMiscSetupDto()))
                .setOrganismC(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismC(), new MicrobiologyMiscSetupDto()))
                .setOrganismUnitC(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetupDto(microbiologyResult.getOrganismUnitC(), new MicrobiologyMiscSetupDto()));
    }

    public static MicrobiologyResult toMicrobiologyResult(MicrobiologyResult microbiologyResult, MicrobiologyResultDto microbiologyResultDto) {
        return microbiologyResult.setId(microbiologyResultDto.getId())
                .setGrowthNoGrowthMethod(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(new MicrobiologyMiscSetup(), microbiologyResultDto.getGrowthNoGrowthMethod()))
                .setGrowthNoGrowthText(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(new MicrobiologyMiscSetup(), microbiologyResultDto.getGrowthNoGrowthText()))
                .setIncubation(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(new MicrobiologyMiscSetup(), microbiologyResultDto.getIncubation()))
                .setOrganismA(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(new MicrobiologyMiscSetup(), microbiologyResultDto.getOrganismA()))
                .setOrganismUnitA(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(new MicrobiologyMiscSetup(), microbiologyResultDto.getOrganismUnitA()))
                .setOrganismB(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(new MicrobiologyMiscSetup(), microbiologyResultDto.getOrganismB()))
                .setOrganismUnitB(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(new MicrobiologyMiscSetup(), microbiologyResultDto.getOrganismUnitB()))
                .setOrganismC(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(new MicrobiologyMiscSetup(), microbiologyResultDto.getOrganismC()))
                .setOrganismUnitC(MicrobiologyMiscSetupTransformService.toMicrobiologyMiscSetup(new MicrobiologyMiscSetup(), microbiologyResultDto.getOrganismUnitC()))
                .setPatientTestDetail(PatientTestDetailTransformService.toPatientTestDetail(microbiologyResultDto.getPatientTestDetailDto(), new PatientTestDetail()));
    }
}
