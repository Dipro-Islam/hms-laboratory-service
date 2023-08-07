package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import co.egen.somch.lis.dto.AnalyzerDto;
import co.egen.somch.lis.entity.Analyzer;
import co.egen.somch.lis.entity.AnalyzerAttribute;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class AnalyzerAttributeTransformService {

  public static AnalyzerAttribute toAnalyzerAttribute(AnalyzerAttribute analyzerAttribute, AnalyzerAttributeDto analyzerAttributeDto) {
    return analyzerAttribute
        .setAnalyzer(AnalyzerTransformService.toAnalyzer(new Analyzer(), analyzerAttributeDto.getAnalyzerDto()))
        .setAnalyzerUid(analyzerAttributeDto.getAnalyzerDto().getAnalyzerUid())
        .setAnalyzerName(analyzerAttributeDto.getAnalyzerDto().getAnalyzerName())
        .setAnalyzerAttributeUid(analyzerAttributeDto.getAnalyzerAttributeUid())
        .setAnalyzerAttributeName(analyzerAttributeDto.getAnalyzerAttributeName())
        .setLisActionModeEnumKey(analyzerAttributeDto.getLisActionModeEnumKey())
        .setResultUnit(analyzerAttributeDto.getResultUnit())
        .setNormalRange(analyzerAttributeDto.getNormalRange());
  }

  public static AnalyzerAttributeDto toAnalyzerAttributeDto(AnalyzerAttributeDto analyzerAttributeDto, AnalyzerAttribute analyzerAttribute) {
    return analyzerAttributeDto.setId(analyzerAttribute.getId())
        .setAnalyzerDto(AnalyzerTransformService.toAnalyzerDto(new AnalyzerDto(), analyzerAttribute.getAnalyzer()))
        .setAnalyzerAttributeUid(analyzerAttribute.getAnalyzerAttributeUid())
        .setAnalyzerAttributeName(analyzerAttribute.getAnalyzerAttributeName())
        .setLisActionModeEnumKey(analyzerAttribute.getLisActionModeEnumKey())
        .setResultUnit(analyzerAttribute.getResultUnit())
        .setNormalRange(analyzerAttribute.getNormalRange())
        .setEnabled(analyzerAttribute.getEnabled());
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
