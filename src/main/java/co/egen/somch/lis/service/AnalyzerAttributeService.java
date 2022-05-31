package co.egen.somch.lis.service;

import co.egen.somch.lis.dto.AnalyzerAttributeDto;
import org.springframework.data.domain.Page;

public interface AnalyzerAttributeService {
    AnalyzerAttributeDto saveAnalyzerAttribute(AnalyzerAttributeDto analyzerAttributeDto);
    AnalyzerAttributeDto updateAnalyzerAttribute(AnalyzerAttributeDto analyzerAttributeDto);
    void delete(String id);
    AnalyzerAttributeDto getByAnalyzerAttributeId(String id);
    Page<AnalyzerAttributeDto> searchAnalyzerAttribute(AnalyzerAttributeDto analyzerAttributeDto);

}
