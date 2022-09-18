package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.MicrobiologyResultSaveDto;
import co.egen.somch.lis.entity.MicrobiologyResult;

public class MicrobiologyResultTransformService {
    public static MicrobiologyResultSaveDto toMicrobiologyResultSaveDTO(MicrobiologyResult microbiologyResult, MicrobiologyResultSaveDto microbiologyResultSaveDto) {
        return microbiologyResultSaveDto.setId(microbiologyResult.getId())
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

    public static MicrobiologyResultSaveDto toMicrobiologyResultReturnDTO(MicrobiologyResult microbiologyResult, MicrobiologyResultSaveDto microbiologyResultSaveDto) {
        return microbiologyResultSaveDto.setId(microbiologyResult.getId())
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

    public static MicrobiologyResult toMicrobiologyResult(MicrobiologyResult microbiologyResult, MicrobiologyResultSaveDto microbiologyResultSaveDto) {
        return microbiologyResult.setId(microbiologyResultSaveDto.getId())
                .setGrowthNoGrowthMethod(microbiologyResultSaveDto.getGrowthNoGrowthMethod())
                .setGrowthNoGrowthText(microbiologyResultSaveDto.getGrowthNoGrowthText())
                .setIncubation(microbiologyResultSaveDto.getIncubation())
                .setGrowthShowA(microbiologyResultSaveDto.getGrowthShowA())
                .setGrowthUnitA(microbiologyResultSaveDto.getGrowthUnitA())
                .setGrowthShowB(microbiologyResultSaveDto.getGrowthShowB())
                .setGrowthUnitB(microbiologyResultSaveDto.getGrowthUnitB())
                .setGrowthShowC(microbiologyResultSaveDto.getGrowthShowC())
                .setGrowthUnitC(microbiologyResultSaveDto.getGrowthUnitC())
                .setPatientTestDetail(microbiologyResultSaveDto.getPatientTestDetail());
    }
}
