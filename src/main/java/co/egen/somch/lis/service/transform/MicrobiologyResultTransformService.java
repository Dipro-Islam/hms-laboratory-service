package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.MicrobiologyResultDto;
import co.egen.somch.lis.entity.MicrobiologyResult;

public class MicrobiologyResultTransformService {
    public static MicrobiologyResultDto toMicrobiologyResultSaveDTO(MicrobiologyResult microbiologyResult, MicrobiologyResultDto microbiologyResultDto) {
        return microbiologyResultDto.setId(microbiologyResult.getId())
                .setGrowthNoGrowthMethod(microbiologyResult.getGrowthNoGrowthMethod())
                .setGrowthNoGrowthText(microbiologyResult.getGrowthNoGrowthText())
                .setIncubation(microbiologyResult.getIncubation())
                .setGrowthShowA(microbiologyResult.getGrowthShowA())
                .setGrowthUnitA(microbiologyResult.getGrowthUnitA())
                .setGrowthShowB(microbiologyResult.getGrowthShowB())
                .setGrowthUnitB(microbiologyResult.getGrowthUnitB())
                .setGrowthShowC(microbiologyResult.getGrowthShowC())
                .setGrowthUnitC(microbiologyResult.getGrowthUnitC())
                .setPatientTestDetail(microbiologyResult.getPatientTestDetail());
    }

    public static MicrobiologyResultDto toMicrobiologyResultReturnDTO(MicrobiologyResult microbiologyResult, MicrobiologyResultDto microbiologyResultDto) {
        return microbiologyResultDto.setId(microbiologyResult.getId())
                .setGrowthNoGrowthMethod(microbiologyResult.getGrowthNoGrowthMethod())
                .setGrowthNoGrowthText(microbiologyResult.getGrowthNoGrowthText())
                .setIncubation(microbiologyResult.getIncubation())
                .setGrowthShowA(microbiologyResult.getGrowthShowA())
                .setGrowthUnitA(microbiologyResult.getGrowthUnitA())
                .setGrowthShowB(microbiologyResult.getGrowthShowB())
                .setGrowthUnitB(microbiologyResult.getGrowthUnitB())
                .setGrowthShowC(microbiologyResult.getGrowthShowC())
                .setGrowthUnitC(microbiologyResult.getGrowthUnitC());
    }

    public static MicrobiologyResult toMicrobiologyResult(MicrobiologyResult microbiologyResult, MicrobiologyResultDto microbiologyResultDto) {
        return microbiologyResult.setId(microbiologyResultDto.getId())
                .setGrowthNoGrowthMethod(microbiologyResultDto.getGrowthNoGrowthMethod())
                .setGrowthNoGrowthText(microbiologyResultDto.getGrowthNoGrowthText())
                .setIncubation(microbiologyResultDto.getIncubation())
                .setGrowthShowA(microbiologyResultDto.getGrowthShowA())
                .setGrowthUnitA(microbiologyResultDto.getGrowthUnitA())
                .setGrowthShowB(microbiologyResultDto.getGrowthShowB())
                .setGrowthUnitB(microbiologyResultDto.getGrowthUnitB())
                .setGrowthShowC(microbiologyResultDto.getGrowthShowC())
                .setGrowthUnitC(microbiologyResultDto.getGrowthUnitC())
                .setPatientTestDetail(microbiologyResultDto.getPatientTestDetail());
    }
}
