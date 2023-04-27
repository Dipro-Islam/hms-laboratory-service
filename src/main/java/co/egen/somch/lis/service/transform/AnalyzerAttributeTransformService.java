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
        return analyzerAttribute.setAnalyzerAttributeName(analyzerAttributeDto.getAnalyzerAttributeName())
                .setAnalyzer(AnalyzerTransformService.toAnalyzer(new Analyzer(), analyzerAttributeDto.getAnalyzerDto()))
                .setAnalyzerAttributeCode(analyzerAttributeDto.getAnalyzerAttributeCode())
                .setAnalyzerName(analyzerAttributeDto.getAnalyzerDto().getAnalyzerName())
                .setResultUnit(analyzerAttributeDto.getResultUnit())
                .setNormalRange(analyzerAttributeDto.getNormalRange());
    }

    public static AnalyzerAttributeDto toAnalyzerAttributeDto(AnalyzerAttributeDto analyzerAttributeDto, AnalyzerAttribute analyzerAttribute) {
        return analyzerAttributeDto.setAnalyzerAttributeName(analyzerAttribute.getAnalyzerAttributeName())
                .setAnalyzerDto(AnalyzerTransformService.toAnalyzerDto(new AnalyzerDto(), analyzerAttribute.getAnalyzer()))
                .setAnalyzerAttributeCode(analyzerAttribute.getAnalyzerAttributeCode())
                .setResultUnit(analyzerAttribute.getResultUnit())
                .setId(analyzerAttribute.getId())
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
