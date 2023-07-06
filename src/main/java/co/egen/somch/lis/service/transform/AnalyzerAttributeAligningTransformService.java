package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import co.egen.somch.lis.dto.TestItemAttributeDto;
import co.egen.somch.lis.entity.AnalyzerAttribute;
import co.egen.somch.lis.entity.AnalyzerAttributeAligning;
import co.egen.somch.lis.entity.TestItemAttribute;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class AnalyzerAttributeAligningTransformService {
    
    public static AnalyzerAttributeAligning toAnalyzerAttributeAligning(AnalyzerAttributeAligning analyzerAttributeAligning,
                                                                        AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        return analyzerAttributeAligning
                .setId(analyzerAttributeAligningDto.getId())
                .setAnalyzerAttribute(null != analyzerAttributeAligningDto.getAnalyzerAttributeId()
                        ? new AnalyzerAttribute(analyzerAttributeAligningDto.getAnalyzerAttributeDto().getId()) : null)
                .setAnalyzerAttributeId(null != analyzerAttributeAligningDto.getAnalyzerAttributeDto()
                        ? analyzerAttributeAligningDto.getAnalyzerAttributeDto().getId() : null)
                .setTestItemAttribute(null != analyzerAttributeAligningDto.getTestItemAttributeDto()
                        ? new TestItemAttribute().setId(analyzerAttributeAligningDto.getTestItemAttributeDto().getId())
                        .setTestItemName(analyzerAttributeAligningDto.getTestItemAttributeDto().getTestItemName()) : null)
                .setTestItemAttributeId(null != analyzerAttributeAligningDto.getTestItemAttributeDto()
                        ? analyzerAttributeAligningDto.getTestItemAttributeDto().getId() : null);
    }
    
    public static AnalyzerAttributeAligningDto toAnalyzerAttributeAligningDto(AnalyzerAttributeAligningDto analyzerAttributeAligningDto,
                                                                              AnalyzerAttributeAligning analyzerAttributeAligning) {
        return analyzerAttributeAligningDto.setAnalyzerAttributeId(null != analyzerAttributeAligning.getAnalyzerAttribute()
                        ? analyzerAttributeAligning.getAnalyzerAttribute().getId() : null)
                .setTestItemAttributeId(analyzerAttributeAligning.getTestItemAttributeId())
                .setAnalyzerAttributeId(analyzerAttributeAligning.getAnalyzerAttributeId())
                .setId(analyzerAttributeAligning.getId()).setEnabled(analyzerAttributeAligningDto.getEnabled());
    }
    
    public static AnalyzerAttributeAligningDto analyzerAttributeAligningDto(AnalyzerAttributeAligning analyzerAttributeAligning) {
    
        return new AnalyzerAttributeAligningDto()
                .setId(analyzerAttributeAligning.getId())
                .setAnalyzerAttributeDto(
                        new AnalyzerAttributeDto()
                                .setId(analyzerAttributeAligning.getAnalyzerAttributeId())
                                .setAnalyzerId(analyzerAttributeAligning.getAnalyzerAttribute().getId())
                                .setAnalyzerName(analyzerAttributeAligning.getAnalyzerAttribute().getAnalyzerName())
                                .setAnalyzerAttributeName(analyzerAttributeAligning.getAnalyzerAttribute()
                                        .getAnalyzerAttributeName())
                )
                .setAnalyzerAttributeId(analyzerAttributeAligning.getAnalyzerAttributeId())
            
                .setTestItemAttributeDto(
                        new TestItemAttributeDto()
                                .setId(analyzerAttributeAligning.getTestItemAttributeId())
                                .setTestItemId(analyzerAttributeAligning.getTestItemAttribute().getTestItem().getId())
                                .setTestItemName(analyzerAttributeAligning.getTestItemAttribute().getTestItem().getName())
                                .setAttributeName(analyzerAttributeAligning.getTestItemAttribute().getAttributeName())
                )
                .setTestItemAttributeId(analyzerAttributeAligning.getTestItemAttributeId())
                .setEnabled(analyzerAttributeAligning.getEnabled());
    }
    
    
    public static List<AnalyzerAttributeAligningDto> toAnalyzerAttributeAligningDtoList(List<AnalyzerAttributeAligning>
                                               analyzerAttributeAlignings,
                                              List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtos) {
        analyzerAttributeAlignings.forEach(analyzerAttributeAligning -> {
            analyzerAttributeAligningDtos.add(analyzerAttributeAligningDto(analyzerAttributeAligning));
        });
        return analyzerAttributeAligningDtos;
    }
    
    public static Page<AnalyzerAttributeAligningDto> toAnalyzerAttributeAligningDtoPage(Page<AnalyzerAttributeAligning>
                                        analyzerAttributeAligningPage, Pageable pageable) {
        List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtos = new ArrayList<>();
        return new PageImpl<>(toAnalyzerAttributeAligningDtoList(analyzerAttributeAligningPage.getContent(),
                analyzerAttributeAligningDtos), pageable, analyzerAttributeAligningPage.getTotalElements());
    }
}
