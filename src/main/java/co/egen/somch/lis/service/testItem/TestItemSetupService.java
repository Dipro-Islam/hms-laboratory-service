package co.egen.somch.lis.service.testItem;

import co.egen.somch.common.dto.billing_service.request.TestItemForBillingRequestDto;
import co.egen.somch.common.dto.lis_service.request_dto.TestItemSearchDto;
import co.egen.somch.common.dto.ris_service.response_dto.TestItemForBillingDto;
import co.egen.somch.lis.dto.TestDetailSearchDto;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemDtoForPrescription;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TestItemSetupService {

  TestItemDto saveTestItemSetup(TestItemDto testItemDto);

  TestItemDto updateTestItemSetup(TestItemDto testItemDto);

  Page<TestItemDto> searchTestItem(TestItemSearchDto TestItemSearchDto);

  List<TestItemDtoForPrescription> testDetailForPrescription(TestDetailSearchDto search);

  List<TestItemForBillingDto> testDetailListForBilling(TestItemForBillingRequestDto testDetailForBillingRequestDto);

  boolean isAlreadyItemExistByItemName(String itemName);

  boolean isAlreadyItemExistByItemCode(String itemCode);

  boolean isAlreadyItemExistByItemNameAndItemCode(String itemName, String itemCode);
}
