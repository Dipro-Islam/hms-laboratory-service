package co.egen.somch.lis.service.testTemplateSetup;

import co.egen.somch.lis.dto.TestTemplateDto;
import co.egen.somch.lis.dto.TestTemplateSearchDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TestTemplateSetupService {
    TestTemplateDto saveTestTemplateSetup(TestTemplateDto testTemplateDto);

    TestTemplateDto updateTestTemplateSetup(TestTemplateDto testTemplateDto);

    void deleteTestTemplateSetup(String id);

    Page<TestTemplateDto> searchAllTestTemplateSetup(TestTemplateSearchDto TestTemplateSearchDto, Pageable pageable);

    TestTemplateDto getTestTemplateSetup(String id);

    List<TestTemplateDto> getAllTestTemplateSetup();

    List<TestTemplateDto> getAllParentTestTemplateSetup();

    List<TestTemplateDto> getAllParentTestTemplateByEnabled();

    boolean isAlreadyTestTemplateExistByName(String templateName);
}
