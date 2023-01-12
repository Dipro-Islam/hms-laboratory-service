package co.egen.somch.lis.service.analyzerAttribute;

import co.egen.somch.lis.controller.requestDto.AnalyzerAttributeSearchDto;
import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import co.egen.somch.lis.projection.AnalyzerAttributeProjection;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AnalyzerAttributeService {
    AnalyzerAttributeDto saveAnalyzerAttribute(AnalyzerAttributeDto analyzerAttributeDto);

    AnalyzerAttributeDto updateAnalyzerAttribute(AnalyzerAttributeDto analyzerAttributeDto);

    void delete(String id);

    AnalyzerAttributeDto getByAnalyzerAttributeId(String id);

    List<AnalyzerAttributeProjection> findListByAnalyzerId(String id);

    Page<AnalyzerAttributeDto> searchAnalyzerAttribute(AnalyzerAttributeSearchDto analyzerAttributeSearchDto);

    List<AnalyzerAttributeDto> findAllAnalyzerAttribute(Boolean enabled);
    boolean isAlreadyAnalyzerAttributeExistByAnalyzerName(String itemName);

    boolean isAlreadyAnalyzerAttributeExistByAnalyzerDto(AnalyzerAttributeDto analyzerAttributeDto);

    String analyzerSaveValidation(AnalyzerAttributeDto analyzerAttributeDto);

    public String analyzerUpdateValidation(AnalyzerAttributeDto analyzerAttributeDto);

}
