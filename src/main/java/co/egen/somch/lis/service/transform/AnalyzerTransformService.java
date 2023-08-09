package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.entity.Analyzer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import static co.egen.somch.common.utill.TransformUtil.copyProp;

import java.util.ArrayList;
import java.util.List;

public class AnalyzerTransformService {

  public static Analyzer toAnalyzer(Analyzer analyzer, AnalyzerDto analyzerDto) {
    analyzer = copyProp(analyzerDto, Analyzer.class);
    analyzer.setEnabled(analyzerDto.getEnabled());
    return analyzer;
  }

  public static AnalyzerDto toAnalyzerDto(AnalyzerDto analyzerDto, Analyzer analyzer) {
    analyzerDto = copyProp(analyzer, AnalyzerDto.class);
    analyzerDto.setEnabled(analyzer.getEnabled());
    return analyzerDto;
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
