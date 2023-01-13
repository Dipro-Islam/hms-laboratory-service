package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestDetailForBillingDto;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.dto.TestItemDtoForPrescription;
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

public class TestItemTransformService {

  public static TestItemDto toTestItemDto(TestItem testItem, TestItemDto testItemDto) {
    return testItemDto.setId(testItem.getId())
            .setItemId(testItem.getItemId())
            .setName(testItem.getName())
            .setCode(testItem.getCode())
            .setDepartmentId(testItem.getDepartmentId())
            .setDepartmentName(testItem.getDepartmentName())
            .setRate(testItem.getRate())
            .setTestSampleDto(null != testItem.getTestSample() ? new TestSampleDto().setId(testItem.getTestSample().getId()) : null)
            .setSampleName(testItem.getSampleName())
            .setSampleContainerId(testItem.getSampleContainerId())
            .setSampleContainerName(testItem.getSampleContainerName())
            .setPathologyInd(testItem.getPathologyInd())
            .setLaboratoryInd(testItem.getLaboratoryInd())
            .setBloodBankInd(testItem.getBloodBankInd())
            .setReportGroup(testItem.getReportGroup())
            .setTestTemplateId(testItem.getTestTemplateId())
            .setTestTemplateName(testItem.getTestTemplateName())
            .setReportTemplateEnumKey(testItem.getReportTemplateEnumKey())
            .setNormalReportTime(testItem.getNormalReportTime())
            .setName(testItem.getName())
            .setUrgentReportTime(testItem.getUrgentReportTime())
            .setEnabled(testItem.getEnabled());
  }

  public static TestItem toTestItem(TestItem testItem, TestItemDto testItemDto) {
    var testItem1=  testItem.setId(testItemDto.getId())
      .setItemId(testItemDto.getItemId())
      .setCode(testItemDto.getCode())
      .setName(testItemDto.getName())
      .setRate(testItemDto.getRate())
      .setDepartmentId(testItemDto.getDepartmentId())
      .setDepartmentName(testItemDto.getDepartmentName())
      .setTestSample(null != testItemDto.getTestSampleDto() ? new TestSample().setId(testItemDto.getTestSampleDto().getId())
        : (null != testItemDto.getSampleId() ? new TestSample().setId(testItemDto.getSampleId()) : null))
      .setSampleId(testItemDto.getTestSampleDto().getId())
      .setSampleName(testItemDto.getTestSampleDto().getSampleName())
      .setTestSampleContainer(null != testItemDto.getTestSampleContainerDto() ? new TestSampleContainer().setId(testItemDto.getTestSampleContainerDto().getId()) : (null != testItemDto.getSampleContainerId() ? new TestSampleContainer().setId(testItemDto.getSampleContainerId()) : null))
      .setSampleContainerName(testItemDto.getTestSampleContainerDto().getSampleContainerName())
      .setTestTemplate(null != testItemDto.getTestTemplateDto() ? new TestTemplate().setId(testItemDto.getTestTemplateDto().getId()) : (null != testItemDto.getTestTemplateId() ? new TestTemplate().setId(testItemDto.getTestTemplateId()) : null))
      .setTestTemplateId(testItemDto.getTestTemplateDto().getId())
      .setTestTemplateName(testItemDto.getTestTemplateDto().getTemplateName())
      .setReportTemplateEnumKey(testItemDto.getTestTemplateDto().getReportTemplateEnumKey())
      .setNormalReportTime(testItemDto.getNormalReportTime())
      .setUrgentReportTime(testItemDto.getUrgentReportTime())
      .setReportGroup(testItemDto.getReportGroup())
      .setLaboratoryInd(testItemDto.getLaboratoryInd())
      .setPathologyInd(testItemDto.getPathologyInd())
      .setBloodBankInd(testItemDto.getBloodBankInd())
      ;
    testItem1.setEnabled(testItemDto.getEnabled());
    return testItem1;
  }

  public static TestItemDtoForPrescription toTestDetailForPrescriptionDto(TestItem testItem, TestItemDtoForPrescription testItemDtoForPrescription) {
    return testItemDtoForPrescription
      .setId(testItem.getId())
      .setInvestigationId(testItem.getId())
      .setInvestigationName(testItem.getName())
      .setInvestigationCode(testItem.getCode())
      .setDepartmentType("Pathology")
      .setDepartmentId(testItem.getDepartmentId())
      .setDepartmentName(testItem.getDepartmentName())
      .setPathologyInd(testItem.getPathologyInd())
      .setLaboratoryInd(testItem.getLaboratoryInd())
      .setBloodBankInd(testItem.getBloodBankInd())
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
      .setName(testItem.getName())
      .setCode(testItem.getCode())
      .setDepartmentType(DepartmentCategoryEnum.PATHOLOGY.getValue())
      .setDepartmentId(testItem.getDepartmentId())
      .setDepartmentName(testItem.getDepartmentName())
      .setTestRate(testItem.getRate())
      .setNormalReportHour(testItem.getNormalReportTime())
      .setAutoApproved(true);
  }

  public static TestItemDto toTestItemDto(TestItem testItem) {
      TestItemDto testItemDto = new TestItemDto();
      testItemDto.setId(testItem.getId());
      testItemDto.setItemId(testItem.getItemId());
      testItemDto.setCode(testItem.getCode());
      testItemDto.setName(testItem.getName());
      testItemDto.setRate(testItem.getRate());
      testItemDto.setDepartmentId(testItem.getDepartmentId());
      testItemDto.setDepartmentName(testItem.getDepartmentName());
      testItemDto.setSampleId(testItem.getSampleId());
      testItemDto.setSampleName(testItem.getSampleName());
      testItemDto.setSampleContainerId(testItem.getSampleContainerId());
      testItemDto.setSampleContainerName(testItem.getSampleContainerName());
      testItemDto.setTestTemplateId(testItem.getTestTemplateId());
      testItemDto.setTestTemplateName(testItem.getTestTemplateName());
      testItemDto.setReportTemplateEnumKey(testItem.getReportTemplateEnumKey());
      testItemDto.setNormalReportTime(testItem.getNormalReportTime());
      testItemDto.setUrgentReportTime(testItem.getUrgentReportTime());
      testItemDto.setReportGroup(testItem.getReportGroup());
      testItemDto.setLaboratoryInd(testItem.getLaboratoryInd());
      testItemDto.setPathologyInd(testItem.getPathologyInd());
      testItemDto.setBloodBankInd(testItem.getBloodBankInd());
      return testItemDto;

  }
}
