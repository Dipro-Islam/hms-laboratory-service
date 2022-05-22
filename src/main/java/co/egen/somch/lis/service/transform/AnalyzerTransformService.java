package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.entity.Analyzer;

public class AnalyzerTransformService {

    public static Analyzer toAnalyzerDto(Analyzer analyzer, AnalyzerDto analyzerDto){
        return analyzer.setId(analyzerDto.getId())
                .setAnalyzerUid(analyzerDto.getAnalyzerUid())
                .setAnalyzerName(analyzerDto.getAnalyzerName())
                .setLisInterface(analyzerDto.getLisInterface());
    }

    public static AnalyzerDto toAnalyzer(Analyzer analyzer, AnalyzerDto analyzerDto){
        return analyzerDto.setId(analyzer.getId())
                .setAnalyzerUid(analyzer.getAnalyzerUid())
                .setAnalyzerName(analyzer.getAnalyzerName())
                .setLisInterface(analyzer.getLisInterface());
    }

}
