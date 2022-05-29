package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.dto.TestSampleSetupDto;
import co.egen.somch.lis.entity.Analyzer;
import co.egen.somch.lis.entity.TestSampleSetup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class AnalyzerTransformService {

    public static Analyzer toAnalyzer(Analyzer analyzer, AnalyzerDto analyzerDto){
        return analyzer.setId(analyzerDto.getId())
                .setAnalyzerUid(analyzerDto.getAnalyzerUid())
                .setAnalyzerName(analyzerDto.getAnalyzerName())
                .setLisInterface(analyzerDto.getLisInterface());
    }

    public static AnalyzerDto toAnalyzerDto(AnalyzerDto analyzerDto, Analyzer analyzer){
        return analyzerDto.setId(analyzer.getId())
                .setAnalyzerUid(analyzer.getAnalyzerUid())
                .setAnalyzerName(analyzer.getAnalyzerName())
                .setLisInterface(analyzer.getLisInterface());
    }

    public static List<AnalyzerDto> toAnalyzerDtoList(List<Analyzer> analyzers, List<AnalyzerDto> analyzerDtos) {
        analyzers.forEach(analyzer -> {
            analyzerDtos.add(toAnalyzerDto(new AnalyzerDto(), analyzer));
        });
        return analyzerDtos;
    }

    public static Page<AnalyzerDto> toAnalyzerDtoPage(Page<Analyzer> analyzerPage, Pageable pageable) {
        List<AnalyzerDto> analyzerDtos = new ArrayList<>();
        return new PageImpl<>(toAnalyzerDtoList(analyzerPage.getContent(), analyzerDtos), pageable, analyzerPage.getTotalElements());
    }

}
