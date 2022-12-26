package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestDetailForBillingDto;
import co.egen.somch.lis.dto.TestDetailForPrescriptionDto;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestSampleDto;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestSample;
import co.egen.somch.lis.entity.TestSampleContainer;
import co.egen.somch.lis.entity.TestTemplate;
import co.egen.somch.lis.enums.DepartmentCategoryEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class TestItemTransformSetupService {
  public static TestItemDto toTestItemDto(TestItem testItem, TestItemDto testItemDto) {
    return testItemDto.setId(testItem.getId())
            .setItemId(testItem.getItemId())
            .setItemName(testItem.getItemName())
            .setTestItemCode(testItem.getTestItemCode())
            .setDepartmentId(testItem.getDepartmentId())
            .setDepartmentName(testItem.getDepartmentName())
            .setTestItemRate(testItemDto.getTestItemRate())
            .setTestSampleDto(null != testItem.getTestSample() ? new TestSampleDto().setId(testItem.getTestSample().getId()) : null)
            .setSampleId(testItem.getSampleId())
            .setTestSampleContainerDto(testItemDto.getTestSampleContainerDto())
            .setTestTemplateDto(testItemDto.getTestTemplateDto())
            .setTestTemplateId(testItem.getTestTemplateId())
            .setNormalReportTime(testItem.getNormalReportTime())
            .setItemName(testItem.getItemName())
            .setUrgentReportTime(testItem.getUrgentReportTime())
            .setSampleCollectionNote(testItem.getSampleCollectionNote())
            .setEnabled(testItem.getEnabled());
  }

  public static TestItem toTestItem(TestItem testItem, TestItemDto testItemDto) {
    return testItem.setId(testItemDto.getId())
            .setItemId(testItemDto.getItemId())
            .setItemName(testItemDto.getItemName())
            .setTestItemCode(testItemDto.getTestItemCode())
            .setDepartmentId(testItemDto.getDepartmentId())
            .setDepartmentName(testItemDto.getDepartmentName())
            .setTestSample(null != testItemDto.getTestSampleDto() ? new TestSample().setId(testItemDto.getTestSampleDto().getId()) : (null != testItemDto.getSampleId() ? new TestSample().setId(testItemDto.getSampleId()) : null))
            .setTestItemRate(testItemDto.getTestItemRate())
            .setSampleId(testItemDto.getSampleId())
            .setTestSampleContainer(null != testItemDto.getTestSampleContainerDto() ? new TestSampleContainer().setId(testItemDto.getTestSampleContainerDto().getId()) : (null != testItemDto.getSampleContainerId() ? new TestSampleContainer().setId(testItemDto.getSampleContainerId()) : null))
            .setTestTemplate(null != testItemDto.getTestTemplateDto() ? new TestTemplate().setId(testItemDto.getTestTemplateDto().getId()) : (null != testItemDto.getTestTemplateId() ? new TestTemplate().setId(testItemDto.getTestTemplateId()) : null))
            .setTestTemplateId(testItemDto.getTestTemplateId())
            .setNormalReportTime(testItemDto.getNormalReportTime())
            .setItemName(testItemDto.getItemName())
            .setReportGroup(testItemDto.getReportGroup())
            .setLaboratoryInd(testItemDto.getLaboratoryInd())
            .setPathologyInd(testItemDto.getPathologyInd())
            .setBloodBankInd(testItemDto.getBloodBankInd())
            .setUrgentReportTime(testItemDto.getUrgentReportTime())
            .setSubTemplateId(testItemDto.getSubTemplateId())
            .setSampleCollectionNote(testItemDto.getSampleCollectionNote());
  }

  public static TestDetailForPrescriptionDto toTestDetailForPrescriptionDto(TestItem testItem, TestDetailForPrescriptionDto dto) {
    return dto.setInvestigationId(testItem.getId())
            .setInvestigationName(testItem.getItemName())
            .setInvestigationCode(testItem.getTestItemCode())
            .setDepartmentType("Pathology")
            .setDepartmentId(testItem.getDepartmentId())
            .setDepartmentName(testItem.getDepartmentName())
            .setBranchId("1");
  }

  public static List<TestItemDto> toTestItemDtoList(List<TestItem> TestItemSetups, List<TestItemDto> testItemDtoList) {
    TestItemSetups.forEach(TestItem -> {
      testItemDtoList.add(toTestItemDto(TestItem, new TestItemDto()));
    });
    return testItemDtoList;
  }

  public static Page<TestItemDto> toTestItemDtoPage(Page<TestItem> testItemPage, Pageable pageable) {
    List<TestItemDto> testItemDtoList = new ArrayList<>();
    return new PageImpl<>(toTestItemDtoList(testItemPage.getContent(), testItemDtoList), pageable, testItemPage.getTotalElements());
  }

  public static TestDetailForBillingDto toTestDetailForBillingDto(TestItem testItem, TestDetailForBillingDto dto) {
    return dto.setTestId(testItem.getId())
            .setId(testItem.getId())
            .setItemId(testItem.getItemId())
            .setTestName(testItem.getItemName())
            .setTestCode(testItem.getTestItemCode())
            .setDepartmentType(DepartmentCategoryEnum.PATHOLOGY.getValue())
            .setDepartmentId(testItem.getDepartmentId())
            .setDepartmentName(testItem.getDepartmentName())
            .setTestRate(testItem.getTestItemRate())
            .setNormalReportHour(testItem.getNormalReportTime())
            .setAutoApproved(true);
  }
}
