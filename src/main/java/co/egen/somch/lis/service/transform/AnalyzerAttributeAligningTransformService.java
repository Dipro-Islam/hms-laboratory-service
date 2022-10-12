package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import co.egen.somch.lis.entity.AnalyzerAttribute;
import co.egen.somch.lis.entity.AnalyzerAttributeAligning;
import co.egen.somch.lis.entity.TestItemAttribute;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class AnalyzerAttributeAligningTransformService {

    public static AnalyzerAttributeAligning toAnalyzerAttributeAligning(AnalyzerAttributeAligning analyzerAttributeAligning, AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {
        return analyzerAttributeAligning
                .setId(analyzerAttributeAligningDto.getId())
                .setAnalyzerAttribute(new AnalyzerAttribute(analyzerAttributeAligningDto.getAnalyzerAttributeDto().getId()))
                .setAnalyzerAttributeId(analyzerAttributeAligningDto.getAnalyzerAttributeDto().getId())
                .setTestItemAttribute(new TestItemAttribute().setId(analyzerAttributeAligningDto.getTestItemAttributeDto().getId()))
                .setAnalyzerAttributeId(analyzerAttributeAligningDto.getTestItemAttributeDto().getId());
    }

    public static AnalyzerAttributeAligningDto toAnalyzerAttributeAligningDto(AnalyzerAttributeAligningDto analyzerAttributeAligningDto, AnalyzerAttributeAligning analyzerAttributeAligning) {
        return analyzerAttributeAligningDto.setAnalyzerAttributeId(analyzerAttributeAligning.getAnalyzerAttribute().getId())
                .setTestItemAttributeId(analyzerAttributeAligning.getTestItemAttributeId())
                .setAnalyzerAttributeId(analyzerAttributeAligning.getAnalyzerAttributeId())
                .setId(analyzerAttributeAligning.getId());
    }

    public static List<AnalyzerAttributeAligningDto> toAnalyzerAttributeAligningDtoList(List<AnalyzerAttributeAligning> analyzerAttributeAlignings, List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtos) {
        analyzerAttributeAlignings.forEach(analyzerAttributeAligning -> {
            analyzerAttributeAligningDtos.add(toAnalyzerAttributeAligningDto(new AnalyzerAttributeAligningDto(), analyzerAttributeAligning));
        });
        return analyzerAttributeAligningDtos;
    }

    public static Page<AnalyzerAttributeAligningDto> toAnalyzerAttributeAligningDtoPage(Page<AnalyzerAttributeAligning> analyzerAttributeAligningPage, Pageable pageable) {
        List<AnalyzerAttributeAligningDto> analyzerAttributeAligningDtos = new ArrayList<>();
        return new PageImpl<>(toAnalyzerAttributeAligningDtoList(analyzerAttributeAligningPage.getContent(), analyzerAttributeAligningDtos), pageable, analyzerAttributeAligningPage.getTotalElements());
    }
}
