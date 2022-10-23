package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.MicrobiologyResultDto;
import co.egen.somch.lis.entity.MicrobiologyResult;

public class MicrobiologyResultTransformService {
    public static MicrobiologyResultDto toMicrobiologyResultSaveDTO(MicrobiologyResult microbiologyResult, MicrobiologyResultDto microbiologyResultDto) {
        return microbiologyResultDto.setId(microbiologyResult.getId())
                .setGrowthNoGrowthMethod(microbiologyResult.getGrowthNoGrowthMethod())
                .setGrowthNoGrowthText(microbiologyResult.getGrowthNoGrowthText())
                .setIncubation(microbiologyResult.getIncubation())
                .setOrgansimA(microbiologyResult.getOrgansimA())
                .setOrgansimUnitA(microbiologyResult.getOrgansimUnitA())
                .setOrgansimB(microbiologyResult.getOrgansimB())
                .setOrgansimUnitB(microbiologyResult.getOrgansimUnitB())
                .setOrgansimC(microbiologyResult.getOrgansimC())
                .setOrgansimUnitC(microbiologyResult.getOrgansimUnitC())
                .setPatientTestDetail(microbiologyResult.getPatientTestDetail());
    }

    public static MicrobiologyResultDto toMicrobiologyResultReturnDTO(MicrobiologyResult microbiologyResult, MicrobiologyResultDto microbiologyResultDto) {
        return microbiologyResultDto.setId(microbiologyResult.getId())
                .setGrowthNoGrowthMethod(microbiologyResult.getGrowthNoGrowthMethod())
                .setGrowthNoGrowthText(microbiologyResult.getGrowthNoGrowthText())
                .setIncubation(microbiologyResult.getIncubation())
                .setOrgansimA(microbiologyResult.getOrgansimA())
                .setOrgansimUnitA(microbiologyResult.getOrgansimUnitA())
                .setOrgansimB(microbiologyResult.getOrgansimB())
                .setOrgansimUnitB(microbiologyResult.getOrgansimUnitB())
                .setOrgansimC(microbiologyResult.getOrgansimC())
                .setOrgansimUnitC(microbiologyResult.getOrgansimUnitC());
    }

    public static MicrobiologyResult toMicrobiologyResult(MicrobiologyResult microbiologyResult, MicrobiologyResultDto microbiologyResultDto) {
        return microbiologyResult.setId(microbiologyResultDto.getId())
                .setGrowthNoGrowthMethod(microbiologyResultDto.getGrowthNoGrowthMethod())
                .setGrowthNoGrowthText(microbiologyResultDto.getGrowthNoGrowthText())
                .setIncubation(microbiologyResultDto.getIncubation())
                .setOrgansimA(microbiologyResultDto.getOrgansimA())
                .setOrgansimUnitA(microbiologyResultDto.getOrgansimUnitA())
                .setOrgansimB(microbiologyResultDto.getOrgansimB())
                .setOrgansimUnitB(microbiologyResultDto.getOrgansimUnitB())
                .setOrgansimC(microbiologyResultDto.getOrgansimC())
                .setOrgansimUnitC(microbiologyResultDto.getOrgansimUnitC())
                .setPatientTestDetail(microbiologyResultDto.getPatientTestDetail());
    }
}
