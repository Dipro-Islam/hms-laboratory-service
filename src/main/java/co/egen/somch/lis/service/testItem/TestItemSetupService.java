package co.egen.somch.lis.service.testItem;

import co.egen.somch.lis.dto.*;
import co.egen.somch.lis.dto.TestItemDtoForPrescription;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TestItemSetupService {
    TestItemDto saveTestItemSetup(TestItemDto testItemDto);

    TestItemDto updateTestItemSetup(TestItemDto testItemDto);

    Page<TestItemDto> searchTestItem(TestItemSearchDto TestItemSearchDto);

    List<TestItemDtoForPrescription> testDetailForPrescription(TestDetailSearchDto search);

    List<TestDetailForBillingDto> testDetailListForBilling(TestDetailSearchDto search);

    List<TestDetailForBillingDto> testDetailListForBilling(TestDetailBillingRequestDto testDetailBillingRequestDto);

    boolean isAlreadyItemExistByItemName(String itemName);
    boolean isAlreadyItemExistByItemCode(String itemCode);
    boolean isAlreadyItemExistByItemNameAndItemCode(String itemName, String itemCode);
}
