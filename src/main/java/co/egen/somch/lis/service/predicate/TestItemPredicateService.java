package co.egen.somch.lis.service.predicate;

import co.egen.somch.common.dto.billing_service.request.TestItemForBillingRequestDto;
import co.egen.somch.common.dto.lis_service.request_dto.TestItemSearchDto;
import co.egen.somch.lis.entity.QTestItem;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

public class TestItemPredicateService {

  private final static QTestItem Q_TEST_ITEM = QTestItem.testItem;

  public static Predicate searchForBilling(TestItemForBillingRequestDto testItemForBillingRequestDto) {
    BooleanBuilder bb = new BooleanBuilder();
    if (!CollectionUtils.isEmpty(testItemForBillingRequestDto.getTestIdList())) {
      bb.or(Q_TEST_ITEM.id.in(testItemForBillingRequestDto.getTestIdList()));
    }
    if (null != testItemForBillingRequestDto.getLaboratoryInd()) {
      bb.and(Q_TEST_ITEM.laboratoryInd.eq(testItemForBillingRequestDto.getLaboratoryInd()));
    }
    if (null != testItemForBillingRequestDto.getPathologyInd()) {
      bb.and(Q_TEST_ITEM.pathologyInd.eq(testItemForBillingRequestDto.getPathologyInd()));
    }
    if (null != testItemForBillingRequestDto.getBloodBankInd()) {
      bb.and(Q_TEST_ITEM.bloodBankInd.eq(testItemForBillingRequestDto.getBloodBankInd()));
    }
    if (!CollectionUtils.isEmpty(testItemForBillingRequestDto.getDepartmentIdList())) {
      bb.and(Q_TEST_ITEM.departmentId.in(testItemForBillingRequestDto.getDepartmentIdList()));
    }
    bb.and(Q_TEST_ITEM.enabled.eq(true));
    return bb;
  }

  public static Predicate searchEnabledTestItem(TestItemSearchDto testItemSearchDto) {
    BooleanBuilder bb = new BooleanBuilder();
    if (StringUtils.isNotBlank(testItemSearchDto.getGlobalSearchText())) {
      bb.or(Q_TEST_ITEM.name.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()))
        .or(Q_TEST_ITEM.code.containsIgnoreCase(testItemSearchDto.getGlobalSearchText()));
    }
    if (StringUtils.isNotBlank(testItemSearchDto.getTestItemName())) {
      bb.and(Q_TEST_ITEM.name.containsIgnoreCase(testItemSearchDto.getTestItemName()));
    }
    if (StringUtils.isNotBlank(testItemSearchDto.getSampleId())) {
      bb.and(Q_TEST_ITEM.testSampleId.eq(testItemSearchDto.getSampleId()));
    }
    if (StringUtils.isNotBlank(testItemSearchDto.getDepartmentId())) {
      bb.and(Q_TEST_ITEM.departmentId.eq(testItemSearchDto.getDepartmentId()));
    }
    if (StringUtils.isNotBlank(testItemSearchDto.getTemplateId())) {
      bb.and(Q_TEST_ITEM.testTemplateId.eq(testItemSearchDto.getTemplateId()));
    }
    if (StringUtils.isNotBlank(testItemSearchDto.getCode())) {
      bb.and(Q_TEST_ITEM.code.containsIgnoreCase(testItemSearchDto.getCode()));
    }
    if (null != testItemSearchDto.getLaboratoryInd()) {
      bb.and(Q_TEST_ITEM.laboratoryInd.eq(testItemSearchDto.getLaboratoryInd()));
    }
    if (null != testItemSearchDto.getPathologyInd()) {
      bb.and(Q_TEST_ITEM.pathologyInd.eq(testItemSearchDto.getPathologyInd()));
    }
    if (null != testItemSearchDto.getBloodBankInd()) {
      bb.and(Q_TEST_ITEM.bloodBankInd.eq(testItemSearchDto.getBloodBankInd()));
    }
    if (null != testItemSearchDto.getEnabled()) {
      bb.and(Q_TEST_ITEM.enabled.eq(testItemSearchDto.getEnabled()));
    }
    return bb;
  }

}
