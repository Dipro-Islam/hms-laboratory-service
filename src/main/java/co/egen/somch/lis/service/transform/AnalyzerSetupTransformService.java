package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.AnalyzerSetupDto;
import co.egen.somch.lis.entity.AnalyzerSetup;

public class AnalyzerSetupTransformService {


    public static AnalyzerSetupDto mapAnalyzerSetupDto(AnalyzerSetup analyzerStup, AnalyzerSetupDto analyzerSetupDto) {
        return analyzerSetupDto
                .setId(analyzerStup.getId());
    }

    public static AnalyzerSetup mapAnalyzerSetup(AnalyzerSetup analyzerStup, AnalyzerSetupDto analyzerSetupDto) {
        return analyzerStup
                .setId(analyzerSetupDto.getId());
    }
}
