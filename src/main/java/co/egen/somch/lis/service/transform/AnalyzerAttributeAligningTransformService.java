package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.*;
import co.egen.somch.lis.entity.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

import static co.egen.somch.common.utill.TransformUtil.copyProp;

public class AnalyzerAttributeAligningTransformService {

  public static AnalyzerAttributeAligning toAnalyzerAttributeAligning(AnalyzerAttributeAligning analyzerAttributeAligning,
                                                                      AnalyzerAttributeAligningDto analyzerAttributeAligningDto) {

    analyzerAttributeAligning = copyProp(analyzerAttributeAligningDto, AnalyzerAttributeAligning.class);
    analyzerAttributeAligning.setAnalyzer(copyProp(analyzerAttributeAligningDto.getAnalyzerDto(), Analyzer.class));
    analyzerAttributeAligning.setAnalyzerUid(analyzerAttributeAligningDto.getAnalyzerDto().getAnalyzerUid());
    analyzerAttributeAligning.setAnalyzerName(analyzerAttributeAligningDto.getAnalyzerDto().getAnalyzerName());
    analyzerAttributeAligning.setAnalyzerAttribute(copyProp(analyzerAttributeAligningDto.getAnalyzerAttributeDto(), AnalyzerAttribute.class));
    analyzerAttributeAligning.setAnalyzerAttributeUid(analyzerAttributeAligningDto.getAnalyzerAttributeDto().getAnalyzerAttributeUid());
    analyzerAttributeAligning.setAnalyzerAttributeName(analyzerAttributeAligningDto.getAnalyzerAttributeDto().getAnalyzerAttributeName());
    analyzerAttributeAligning.setTestItem(copyProp(analyzerAttributeAligningDto.getTestItemDto(), TestItem.class));
    analyzerAttributeAligning.setTestItemName(analyzerAttributeAligningDto.getTestItemDto().getName());
    analyzerAttributeAligning.setTestItemAttribute(copyProp(analyzerAttributeAligningDto.getTestItemAttributeDto(), TestItemAttribute.class));
    analyzerAttributeAligning.setTestAttributeName(analyzerAttributeAligningDto.getTestItemAttributeDto().getAttributeName());
    analyzerAttributeAligning.setEnabled(analyzerAttributeAligningDto.getEnabled());
    return analyzerAttributeAligning;
  }

  public static AnalyzerAttributeAligningDto toAnalyzerAttributeAligningDto(AnalyzerAttributeAligningDto analyzerAttributeAligningDto, AnalyzerAttributeAligning analyzerAttributeAligning) {

    analyzerAttributeAligningDto = copyProp(analyzerAttributeAligning, AnalyzerAttributeAligningDto.class);
    analyzerAttributeAligningDto.setAnalyzerDto(copyProp(analyzerAttributeAligning.getAnalyzer(), AnalyzerDto.class));
    analyzerAttributeAligningDto.setAnalyzerUid(analyzerAttributeAligning.getAnalyzerUid());
    analyzerAttributeAligningDto.setAnalyzerName(analyzerAttributeAligning.getAnalyzerName());
    analyzerAttributeAligningDto.setAnalyzerAttributeDto(copyProp(analyzerAttributeAligning.getAnalyzerAttribute(), AnalyzerAttributeDto.class));
    analyzerAttributeAligningDto.setAnalyzerAttributeUid(analyzerAttributeAligning.getAnalyzerAttributeUid());
    analyzerAttributeAligningDto.setAnalyzerAttributeName(analyzerAttributeAligning.getAnalyzerAttributeName());
    analyzerAttributeAligningDto.setTestItemDto(copyProp(analyzerAttributeAligning.getTestItem(), TestItemDto.class));
    analyzerAttributeAligningDto.setTestItemName(analyzerAttributeAligning.getTestItemName());
    analyzerAttributeAligningDto.setTestItemAttributeDto(copyProp(analyzerAttributeAligning.getTestItemAttribute(), TestItemAttributeDto.class));
    analyzerAttributeAligningDto.setTestAttributeName(analyzerAttributeAligning.getTestAttributeName());
    analyzerAttributeAligningDto.setEnabled(analyzerAttributeAligning.getEnabled());
    return analyzerAttributeAligningDto;
  }
    
    /*public static AnalyzerAttributeAligningDto toAnalyzerAttributeAligningDto(AnalyzerAttributeAligningDto analyzerAttributeAligningDto,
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
    }*/
}
