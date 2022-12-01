package co.egen.somch.lis.service.testItem;

import co.egen.somch.lis.dto.TestDetailBillingRequestDto;
import co.egen.somch.lis.dto.TestDetailForBillingDto;
import co.egen.somch.lis.dto.TestDetailForPrescriptionDto;
import co.egen.somch.lis.dto.TestDetailSearchDto;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemSearchDto;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.projection.TestItemProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TestItemSetupService {
    TestItemDto saveTestItemSetup(TestItemDto testItemDto);

    TestItemDto updateTestItemSetup(TestItemDto testItemDto);

    void deleteTestItemSetup(String id);

    Page<TestItemProjection> getAllTestItemSetup(TestItemSearchDto TestItemSearchDto, Pageable pageable);

    TestItemProjection getTestItemSetup(String id);

    TestItem getTestItemSetupEntity(String id);

    List<TestItemProjection> getAllTestItemSetup();

    List<TestDetailForPrescriptionDto> testDetailForPrescription(TestDetailSearchDto search);

    List<TestDetailForBillingDto> testDetailListForBilling(TestDetailSearchDto search);

    List<TestDetailForBillingDto> testDetailListForBilling(TestDetailBillingRequestDto testDetailBillingRequestDto);

    List<TestDetailForPrescriptionDto> testDetailByPrescription(TestDetailSearchDto search);

    Page<TestItemProjection> getAllTestItemSetupByName(TestItemSearchDto testItemSearchDto, Pageable pageable);

    Page<TestItemDto> getAllTestItemByEnabled(TestItemSearchDto testItemSearchDto, Pageable pageable);
    boolean isAlreadyItemExistByItemName(String itemName);
    boolean isAlreadyItemExistByItemCode(String itemCode);
    boolean isAlreadyItemExistByItemNameAndItemCode(String itemName, String itemCode);
}
