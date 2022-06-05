package co.egen.somch.lis.service.testTemplateSetup;

import co.egen.somch.lis.dto.TestTemplateDto;
import co.egen.somch.lis.dto.TestTemplateSearchDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface TestTemplateSetupService {
    TestTemplateDto saveTestTemplateSetup(TestTemplateDto testTemplateDto);

    TestTemplateDto updateTestTemplateSetup(TestTemplateDto testTemplateDto);

    void deleteTestTemplateSetup(String id);

    Page<TestTemplateDto> getAllTestTemplateSetup(TestTemplateSearchDto TestTemplateSearchDto, Pageable pageable);

    TestTemplateDto getTestTemplateSetup(String id);
}
