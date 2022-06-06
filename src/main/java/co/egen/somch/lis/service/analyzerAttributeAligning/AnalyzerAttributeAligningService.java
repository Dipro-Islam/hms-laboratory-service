package co.egen.somch.lis.service.analyzerAttributeAligning;

import co.egen.somch.lis.dto.AnalyzerAttributeAligningDto;
import org.springframework.data.domain.Page;

public interface AnalyzerAttributeAligningService {
    AnalyzerAttributeAligningDto saveAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeMapDto);
    AnalyzerAttributeAligningDto updateAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeMapDto);
    void delete(String id);
    AnalyzerAttributeAligningDto getByAnalyzerAttributeAligningId(String id);
    Page<AnalyzerAttributeAligningDto> searchAnalyzerAttributeAligning(AnalyzerAttributeAligningDto analyzerAttributeMapDto);
}
