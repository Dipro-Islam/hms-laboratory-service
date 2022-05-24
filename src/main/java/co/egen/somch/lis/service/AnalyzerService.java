package co.egen.somch.lis.service;

import co.egen.somch.lis.dto.AnalyzerDto;

public interface AnalyzerService {
    AnalyzerDto saveAnalyzer(AnalyzerDto analyzerDto);
    AnalyzerDto updateAnalyzer(AnalyzerDto analyzerDto);
    void delete(String id);
    AnalyzerDto getByAnalyzerId(String id);
}
