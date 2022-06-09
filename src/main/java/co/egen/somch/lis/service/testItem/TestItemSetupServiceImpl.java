package co.egen.somch.lis.service.testItem;

import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemSearchDto;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.exception.NotFoundException;
import co.egen.somch.lis.repository.TestItemRepository;
import co.egen.somch.lis.service.predicate.TestItemPredicateService;
import co.egen.somch.lis.service.transform.TestItemTransformSetupService;
import com.querydsl.core.types.Predicate;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class TestItemSetupServiceImpl implements TestItemSetupService {
    private final TestItemRepository testItemRepository;


    @Override
    public TestItemDto saveTestItemSetup(TestItemDto testItemDto) {
        return TestItemTransformSetupService.toTestItemDto(testItemRepository.save(TestItemTransformSetupService.toTestItem(new TestItem(), testItemDto)), new TestItemDto());
    }

    @Override
    public TestItemDto updateTestItemSetup(TestItemDto testItemDto) {
        return TestItemTransformSetupService.toTestItemDto(testItemRepository.save(TestItemTransformSetupService.toTestItem(new TestItem(), testItemDto)), new TestItemDto());
    }

    @Override
    public void deleteTestItemSetup(String id) {
        testItemRepository.deleteById(id);
    }

    @Override
    public Page<TestItemDto> getAllTestItemSetup(TestItemSearchDto testItemSearchDto, Pageable pageable) {
        Predicate predicate = TestItemPredicateService.searchTestItemSetup(testItemSearchDto);
        return TestItemTransformSetupService.toTestItemDtoPage(testItemRepository.findAll(predicate, pageable), pageable);
    }

    @Override
    public List<TestItemDto> getAllTestItemSetup() {
        List<TestItemDto> testItemDtoList = new ArrayList<>();
        return TestItemTransformSetupService.toTestItemDtoList(testItemRepository.findAll(), testItemDtoList);
    }

    @Override
    public TestItemDto getTestItemSetup(String id) {
        TestItemDto testItem = new TestItemDto();
        return TestItemTransformSetupService.toTestItemDto(testItemRepository.findById(id).orElseThrow(() -> new NotFoundException("Test od", "id", id)), testItem);
    }

    public TestItem getTestItemSetupEntity(String id) {
        return testItemRepository.findById(id).orElseThrow(()-> new NotFoundException("Test id", "id", id));
    }
}
