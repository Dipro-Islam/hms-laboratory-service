package co.egen.somch.lis.service.analyzer;

import co.egen.somch.lis.dto.AnalyzerDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AnalyzerService {
    AnalyzerDto saveAnalyzer(AnalyzerDto analyzerDto);
    AnalyzerDto updateAnalyzer(AnalyzerDto analyzerDto);
    void delete(String id);
    AnalyzerDto getByAnalyzerId(String id);
    Page<AnalyzerDto> searchAnalyzer(AnalyzerDto analyzerDto);
    List<AnalyzerDto> findAllAnalyzer(Boolean enabled);
    boolean isAlreadyAnalyzerAvailable(String analyzerName);
    boolean isAlreadyAnalyzerAvailable(AnalyzerDto analyzerDto);
    String analyzerSaveValidation(AnalyzerDto analyzerDto);
    String analyzerUpdateValidation(AnalyzerDto analyzerDto);
}
