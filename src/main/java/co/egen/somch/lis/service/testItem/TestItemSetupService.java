package co.egen.somch.lis.service.testItem;

import co.egen.somch.common.dto.billing_service.request.TestDetailForBillingRequestDto;
import co.egen.somch.common.dto.ris_service.response_dto.TestDetailForBillingDto;
import co.egen.somch.lis.dto.TestDetailSearchDto;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemDtoForPrescription;
import co.egen.somch.lis.dto.TestItemSearchDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TestItemSetupService {
    TestItemDto saveTestItemSetup(TestItemDto testItemDto);

    TestItemDto updateTestItemSetup(TestItemDto testItemDto);

    Page<TestItemDto> searchTestItem(TestItemSearchDto TestItemSearchDto);

    List<TestItemDtoForPrescription> testDetailForPrescription(TestDetailSearchDto search);

    List<TestDetailForBillingDto> testDetailListForBilling(TestDetailForBillingRequestDto testDetailForBillingRequestDto);

    boolean isAlreadyItemExistByItemName(String itemName);
    boolean isAlreadyItemExistByItemCode(String itemCode);
    boolean isAlreadyItemExistByItemNameAndItemCode(String itemName, String itemCode);
}
