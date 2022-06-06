package co.egen.somch.lis.service.testItem;

import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemSearchDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TestItemSetupService {
    TestItemDto saveTestItemSetup(TestItemDto testItemDto);

    TestItemDto updateTestItemSetup(TestItemDto testItemDto);

    void deleteTestItemSetup(String id);

    Page<TestItemDto> getAllTestItemSetup(TestItemSearchDto TestItemSearchDto, Pageable pageable);

    TestItemDto getTestItemSetup(String id);

    List<TestItemDto> getAllTestItemSetup();
}
