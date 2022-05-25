package co.egen.somch.lis.service;

import co.egen.somch.lis.dto.AnalyzerDto;
import org.springframework.data.domain.Page;

public interface AnalyzerService {
    AnalyzerDto saveAnalyzer(AnalyzerDto analyzerDto);
    AnalyzerDto updateAnalyzer(AnalyzerDto analyzerDto);
    void delete(String id);
    AnalyzerDto getByAnalyzerId(String id);
    Page<AnalyzerDto> searchAnalyzer(AnalyzerDto analyzerDto);
}
