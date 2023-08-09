package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.entity.Analyzer;
import co.egen.somch.lis.entity.AnalyzerAttribute;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import static co.egen.somch.common.utill.TransformUtil.copyProp;

import java.util.ArrayList;
import java.util.List;

public class AnalyzerAttributeTransformService {

  public static AnalyzerAttribute toAnalyzerAttribute(AnalyzerAttribute analyzerAttribute, AnalyzerAttributeDto analyzerAttributeDto) {
    analyzerAttribute = copyProp(analyzerAttributeDto, AnalyzerAttribute.class);
    analyzerAttribute.setAnalyzer(copyProp(analyzerAttributeDto.getAnalyzerDto(), Analyzer.class));
    analyzerAttribute.setAnalyzerUid(analyzerAttributeDto.getAnalyzerDto().getAnalyzerUid());
    analyzerAttribute.setAnalyzerName(analyzerAttributeDto.getAnalyzerDto().getAnalyzerName());
    analyzerAttribute.setAnalyzerEnabled(analyzerAttributeDto.getAnalyzerDto().getEnabled());
    analyzerAttribute.setEnabled(analyzerAttributeDto.getEnabled());

    return analyzerAttribute;
  }

  public static AnalyzerAttributeDto toAnalyzerAttributeDto(AnalyzerAttributeDto analyzerAttributeDto, AnalyzerAttribute analyzerAttribute) {
    analyzerAttributeDto = copyProp(analyzerAttribute, AnalyzerAttributeDto.class);
    analyzerAttributeDto.setAnalyzerDto(copyProp(analyzerAttribute.getAnalyzer(), AnalyzerDto.class));
    analyzerAttributeDto.setAnalyzerUid(analyzerAttribute.getAnalyzer().getAnalyzerUid());
    analyzerAttributeDto.setAnalyzerName(analyzerAttribute.getAnalyzer().getAnalyzerName());
    analyzerAttributeDto.setAnalyzerEnabled(analyzerAttribute.getAnalyzer().getEnabled());
    analyzerAttributeDto.setEnabled(analyzerAttribute.getEnabled());

    return analyzerAttributeDto;
  }

  public static List<AnalyzerAttributeDto> toAnalyzerAttributeDtoList(List<AnalyzerAttribute> analyzerAttributes, List<AnalyzerAttributeDto> analyzerAttributeDtos) {
    analyzerAttributes.forEach(analyzerAttribute -> {
      analyzerAttributeDtos.add(toAnalyzerAttributeDto(new AnalyzerAttributeDto(), analyzerAttribute));
    });
    return analyzerAttributeDtos;
  }

  public static Page<AnalyzerAttributeDto> toAnalyzerAttributeDtoPage(Page<AnalyzerAttribute> analyzerAttributePage, Pageable pageable) {
    List<AnalyzerAttributeDto> analyzerAttributeDtos = new ArrayList<>();
    return new PageImpl<>(toAnalyzerAttributeDtoList(analyzerAttributePage.getContent(), analyzerAttributeDtos), pageable, analyzerAttributePage.getTotalElements());
  }
}
