package co.egen.somch.lis.service.testItem;

import co.egen.somch.common.enums.billing_service.LisDepartmentEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.*;
import co.egen.somch.lis.dto.TestDetailBillingRequestDto;
import co.egen.somch.lis.dto.TestDetailForBillingDto;
import co.egen.somch.lis.dto.TestDetailSearchDto;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemDtoForPrescription;
import co.egen.somch.lis.dto.TestItemSearchDto;
import co.egen.somch.lis.entity.QTestItem;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.repository.TestItemRepository;
import co.egen.somch.lis.repository.TestTemplateRepository;
import co.egen.somch.lis.service.common.EntityValidationService;
import co.egen.somch.lis.service.predicate.TestItemPredicateService;
import co.egen.somch.lis.service.transform.TestItemTransformService;
import co.egen.somch.lis.service.transform.TestItemTransformSetupService;
import co.egen.somch.lis.utils.Constants;
import com.google.common.collect.Lists;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.EntityNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
@AllArgsConstructor
public class TestItemSetupServiceImpl implements TestItemSetupService {

    private final TestItemRepository testItemRepository;
    private final EntityManager entityManager;
    private final EntityValidationService entityValidationService;

    private final TestTemplateRepository testTemplateRepository;

    @Override
    public TestItemDto saveTestItemSetup(TestItemDto testItemDto) {
        var testItem = TestItemTransformSetupService.toTestItem(new TestItem(), testItemDto);
        return TestItemTransformSetupService.toTestItemDto(testItemRepository.save(testItem), new TestItemDto());
    }

    //todo need good implementation
    @Override
    public TestItemDto updateTestItemSetup(TestItemDto testItemDto) {
        TestItem testItem = testItemRepository.findById(testItemDto.getId()).orElseThrow(
                () ->  new NotFoundException(String.format("Department not found with id: [%s]", testItemDto.getId())));

        var transformedTestItem = TestItemTransformSetupService.toTestItem(testItem, testItemDto);
        return TestItemTransformSetupService.toTestItemDto(testItemRepository.save(transformedTestItem), new TestItemDto());
    }

    @Override
    public Page<TestItemDto> searchTestItem(TestItemSearchDto testItemSearchDto) {

        Predicate predicate = TestItemPredicateService.searchEnabledTestItem(testItemSearchDto);
        if (Objects.nonNull(testItemSearchDto.getPage())) {
            Pageable pageable = PageRequest.of(testItemSearchDto.getPage(), testItemSearchDto.getSize(), Sort.by("createdDate").descending());
            Page<TestItem> testItemPage = testItemRepository.findAll(predicate, pageable);
            List<TestItemDto> testItemDtoList = TestItemTransformService.toTestItemDtoList(testItemPage.getContent(), new ArrayList<>());

            return new PageImpl<>(testItemDtoList, pageable, testItemPage.getTotalElements());

        } else {
            List<TestItem> testItemList = Lists.newArrayList(testItemRepository.findAll(predicate));
            List<TestItemDto> testItemDtoList = TestItemTransformService.toTestItemDtoList(testItemList, new ArrayList<>());
            return new PageImpl<>(testItemDtoList);
        }
    }


    public List<TestItemDtoForPrescription> testDetailForPrescription(TestDetailSearchDto search) {
        JPAQuery<TestItem> query = new JPAQuery<>(entityManager);
        QTestItem qTestItem = QTestItem.testItem;
        BooleanBuilder bb = new BooleanBuilder();
        bb.and(qTestItem.enabled.eq(true))
          .and(qTestItem.name.containsIgnoreCase(search.getSearch()).
            or(qTestItem.code.containsIgnoreCase(search.getSearch())).
            or(qTestItem.departmentName.containsIgnoreCase(search.getSearch())));

        return query.from(qTestItem)
          .where(bb)
          .fetch()
          .stream()
          .map(testItem -> TestItemTransformSetupService.toTestDetailForPrescriptionDto(
            testItem, new TestItemDtoForPrescription()))
          .collect(Collectors.toList());
    }

    public List<TestDetailForBillingDto> testDetailListForBilling(TestDetailSearchDto search) {
        JPAQuery<TestItem> query = new JPAQuery<>(entityManager);
        QTestItem ti = QTestItem.testItem;

        BooleanBuilder booleanBuilder = new BooleanBuilder();
        BooleanBuilder booleanBuilder1 = new BooleanBuilder();
        BooleanBuilder booleanBuilder2 = new BooleanBuilder();
        BooleanBuilder booleanBuilder3 = new BooleanBuilder();
        if (null != search.getLisDepartmentEnums() && !search.getLisDepartmentEnums().isEmpty()) {
            for (LisDepartmentEnum lisDepartmentEnum : search.getLisDepartmentEnums()) {
                if (lisDepartmentEnum.getValue().equals(Constants.LABORATORY)) {
                    booleanBuilder.or(ti.laboratoryInd.eq(true));
                } else if (lisDepartmentEnum.getValue().equals(Constants.PATHOLOGY)) {
                    booleanBuilder.or(ti.pathologyInd.eq(true));
                } else if (lisDepartmentEnum.getValue().equals(Constants.BLOOD_BANK)) {
                    booleanBuilder.or(ti.bloodBankInd.eq(true));
                }
            }
        }

        if (StringUtils.isNotBlank(search.getSearch())) {
            booleanBuilder1.and(ti.name.containsIgnoreCase(search.getSearch()).or(ti.code.containsIgnoreCase(search.getSearch())).or(ti.departmentName.containsIgnoreCase(search.getSearch())));
        }
        if (StringUtils.isNotBlank(search.getTestNameOrCodeParam())) {
            booleanBuilder3.and(ti.name.containsIgnoreCase(search.getTestNameOrCodeParam()).or(ti.code.containsIgnoreCase(search.getTestNameOrCodeParam())));
        }
        booleanBuilder2.and(ti.enabled.eq(true));
        booleanBuilder.and(booleanBuilder1).and(booleanBuilder2).and(booleanBuilder3);

        return query
          .from(ti)
          .where(booleanBuilder)
          .fetch()
          .stream()
          .map(testItem -> TestItemTransformSetupService.toTestDetailForBillingDto(testItem, new TestDetailForBillingDto()))
          .collect(Collectors.toList());
    }


    public List<TestDetailForBillingDto> testDetailListForBilling(TestDetailBillingRequestDto testDetailBillingRequestDto) {
        JPAQuery<TestItem> query = new JPAQuery<>(entityManager);
        QTestItem qTestItem = QTestItem.testItem;
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        BooleanBuilder booleanBuilder1 = new BooleanBuilder();
        BooleanBuilder booleanBuilder2 = new BooleanBuilder();
        BooleanBuilder booleanBuilder3 = new BooleanBuilder();
        if (null != testDetailBillingRequestDto.getLisDepartmentEnums() && !testDetailBillingRequestDto.getLisDepartmentEnums().isEmpty()) {
            for (LisDepartmentEnum lisDepartmentEnum : testDetailBillingRequestDto.getLisDepartmentEnums()) {
                if (lisDepartmentEnum.getValue().equals(Constants.LABORATORY)) {
                    booleanBuilder.or(qTestItem.laboratoryInd.eq(true));
                } else if (lisDepartmentEnum.getValue().equals(Constants.PATHOLOGY)) {
                    booleanBuilder.or(qTestItem.pathologyInd.eq(true));
                } else if (lisDepartmentEnum.getValue().equals(Constants.BLOOD_BANK)) {
                    booleanBuilder.or(qTestItem.bloodBankInd.eq(true));
                }
            }
        }
        if (null != testDetailBillingRequestDto.getIds() && testDetailBillingRequestDto.getIds().size() > 0) {
            booleanBuilder1.and(qTestItem.id.in(testDetailBillingRequestDto.getIds()));
        }

        if (null != testDetailBillingRequestDto.getDepartmentIdList() && testDetailBillingRequestDto.getDepartmentIdList().size() > 0) {
            booleanBuilder3.and(qTestItem.departmentId.in(testDetailBillingRequestDto.getDepartmentIdList()));
        }

        booleanBuilder2.and(qTestItem.enabled.eq(true));
        booleanBuilder.and(booleanBuilder1).and(booleanBuilder2).and(booleanBuilder3);

        return query
          .from(qTestItem)
          .where(booleanBuilder)
          .fetch()
          .stream()
          .map(testItem -> TestItemTransformSetupService.toTestDetailForBillingDto(testItem, new TestDetailForBillingDto()))
          .collect(Collectors.toList());

    }

    @Override
    public boolean isAlreadyItemExistByItemName(String itemName) {
        return testItemRepository.findByNameEqualsIgnoreCase(itemName).isPresent();
    }

    @Override
    public boolean isAlreadyItemExistByItemCode(String itemCode) {
        return testItemRepository.findByCodeEqualsIgnoreCase(itemCode).isPresent();
    }

    @Override
    public boolean isAlreadyItemExistByItemNameAndItemCode(String itemName, String itemCode) {
        return testItemRepository.findByNameAndCodeEqualsIgnoreCase(itemName, itemCode).isPresent();
    }
}
