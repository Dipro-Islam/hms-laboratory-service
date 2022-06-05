package co.egen.somch.lis.service.testItem;

import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemSearchDto;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class TestItemSetupServiceImpl implements TestItemSetupService {
    @Override
    public TestItemDto saveTestItemSetup(TestItemDto testItemDto) {
        return null;
    }

    @Override
    public TestItemDto updateTestItemSetup(TestItemDto testItemDto) {
        return null;
    }

    @Override
    public void deleteTestItemSetup(String id) {

    }

    @Override
    public Page<TestItemDto> getAllTestItemSetup(TestItemSearchDto TestItemSearchDto, Pageable pageable) {
        return null;
    }

    @Override
    public TestItemDto getTestItemSetup(String id) {
        return null;
    }
}
