package co.egen.somch.lis.service.testTemplateSetup;

import co.egen.somch.lis.dto.TestTemplateDto;
import co.egen.somch.lis.dto.TestTemplateSearchDto;
import co.egen.somch.lis.entity.TestTemplate;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.repository.TestTemplateRepository;
import co.egen.somch.lis.service.predicate.TestTemplatePredicate;
import co.egen.somch.lis.service.transform.TestTemplateSetupTransformService;
import com.google.common.collect.Lists;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class TestTemplateSetupServiceImpl implements TestTemplateSetupService {
    private final TestTemplateRepository testTemplateRepository;


    @Override
    public TestTemplateDto saveTestTemplateSetup(TestTemplateDto testTemplateDto) {
        log.info("saveTestTemplateSetup");
        TestTemplate testTemplate = new TestTemplate();
        testTemplate = TestTemplateSetupTransformService.toTestTemplate(testTemplate, testTemplateDto);
        testTemplate.setEnabled(testTemplateDto.getEnabled());
        return TestTemplateSetupTransformService.toTestTemplateDto(testTemplateRepository.save(testTemplate), testTemplateDto);
    }

    @Override
    public TestTemplateDto updateTestTemplateSetup(TestTemplateDto testTemplateDto) {
        log.info("updateTestTemplateSetup");
        TestTemplate testTemplate = new TestTemplate();
        testTemplate = TestTemplateSetupTransformService.toTestTemplate(testTemplate, testTemplateDto);
        testTemplate.setEnabled(testTemplateDto.getEnabled());
        return TestTemplateSetupTransformService.toTestTemplateDto(testTemplateRepository.save(testTemplate), testTemplateDto);
    }

    @Override
    public void deleteTestTemplateSetup(String id) {
        log.info("deleteTestTemplateSetup");
        testTemplateRepository.deleteById(id);
    }

    @Override
    public Page<TestTemplateDto> searchAllTestTemplateSetup(TestTemplateSearchDto testTemplateSearchDto, Pageable pageable) {
        log.info("searchAllTestTemplateSetup");
        Predicate predicate = TestTemplatePredicate.searchTestTemplate(testTemplateSearchDto);
        log.info("get all test template search criteria : " + predicate.toString());
        Pageable pageable1 = PageRequest.of(testTemplateSearchDto.getPage(), testTemplateSearchDto.getSize(), Sort.by("createdDate").descending());
        Page<TestTemplateDto> testTemplateDtoPage = TestTemplateSetupTransformService
                .toTestSampleDtoPage(testTemplateRepository.findAll(predicate, pageable1), pageable);
        List<TestTemplateDto> testTemplateDtoList = testTemplateDtoPage.getContent();
        for (TestTemplateDto testTemplateDto : testTemplateDtoList) {
            if (null != testTemplateDto.getReportTemplateEnumKey())
                testTemplateDto.setParentName(testTemplateRepository.findById(testTemplateDto.getReportTemplateEnumKey())
                        .orElse(new TestTemplate()).getTemplateName());
        }
        return new PageImpl<>(testTemplateDtoList, pageable, testTemplateDtoPage.getTotalElements());
    }

    @Override
    public List<TestTemplateDto> getAllTestTemplateSetup() {
        log.info("getAllTestTemplateSetup");
        List<TestTemplateDto> testTemplateDtoList = new ArrayList<>();
        return TestTemplateSetupTransformService.toTestTemplateDtoList(testTemplateRepository.findAll(), testTemplateDtoList);
    }

    @Override
    public List<TestTemplateDto> getAllParentTestTemplateSetup() {
        log.info("getAllParentTestTemplateSetup");
        Predicate predicate = TestTemplatePredicate.findParent();
        List<TestTemplateDto> testTemplateDtoList = new ArrayList<>();
        return TestTemplateSetupTransformService.toTestTemplateDtoList(Lists.newArrayList(testTemplateRepository.findAll(predicate)),
                testTemplateDtoList);
    }

    @Override
    public TestTemplateDto getTestTemplateSetup(String id) {
        log.info("getTestTemplateContainerSetup");
        TestTemplateDto TestTemplateDto = new TestTemplateDto();
        return TestTemplateSetupTransformService.toTestTemplateDto(testTemplateRepository.findById(id).orElseThrow(() -> new NotFoundException("Test Sample", "id", id)), TestTemplateDto);
    }

    @Override
    public List<TestTemplateDto> getAllParentTestTemplateByEnabled() {
        log.info("getAllParentTestTemplateByEnabled");
        Predicate predicate = TestTemplatePredicate.findParentByEnabled();
        return TestTemplateSetupTransformService.toTestTemplateDtoList(Lists.newArrayList(testTemplateRepository.findAll(predicate)),
                new ArrayList<>());
    }

    @Override
    public boolean isAlreadyTestTemplateExistByName(String templateName) {
        if (testTemplateRepository.findByTemplateName(templateName).isPresent()) {
            return true;
        }
        return false;
    }
}
