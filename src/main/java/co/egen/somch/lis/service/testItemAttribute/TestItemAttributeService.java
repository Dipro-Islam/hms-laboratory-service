package co.egen.somch.lis.service.testItemAttribute;

import co.egen.somch.lis.dto.GlobalTextSearchDto;
import co.egen.somch.lis.dto.TestItemAttributeDto;
import co.egen.somch.lis.projection.TestItemAttributeProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TestItemAttributeService {
    TestItemAttributeDto saveTestTestItemAttribute(TestItemAttributeDto testItemAttributeDto);

    TestItemAttributeDto updateTestTestItemAttribute(TestItemAttributeDto testItemAttributeDto);

    void deleteTestTestItemAttribute(String id);

    Page<TestItemAttributeProjection> getAllTestTestItemAttribute(GlobalTextSearchDto globalTextSearchDto, Pageable pageable);

    TestItemAttributeProjection getTestItemAttribute(String id);

    List<TestItemAttributeProjection> getAllTestTestItemAttribute();

    List<TestItemAttributeProjection> getItemAttributeListByTestItemId(String id);

    List<TestItemAttributeDto> getTestItemAttributeByTestItemId(String id);

    boolean isAlreadyTestItemAttributeExistByTestItemAttributeName(String name, String testItemId);
}
