package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.entity.TestItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class TestItemTransformSetupService {
    public static TestItemDto toTestItemDto(TestItem testItem, TestItemDto testItemDto) {
        return testItemDto.setId(testItem.getId())
                .setItemId(testItem.getItemId())
                .setTestItemUid(testItem.getTestItemUid())
                .setServiceUnitId(testItem.getServiceUnitId())
                .setItemName(testItem.getItemName())
                .setTestSampleSetup(testItem.getTestSampleSetup())
                .setSampleId(testItem.getSampleId())
                .setTestSampleContainer(testItem.getTestSampleContainer())
                .setTestTemplate(testItem.getTestTemplate())
                .setTestTemplateId(testItem.getTestTemplateId())
                .setNormalReportTime(testItem.getNormalReportTime())
                .setUrgentReportTime(testItem.getUrgentReportTime())
                .setSampleCollectionNote(testItem.getSampleCollectionNote())
                .setAnalyzerAttributeAligningList(testItem.getAnalyzerAttributeAligningList())
                .setPatientTestDetailList(testItem.getPatientTestDetailList())
                .setPatientTestResultList(testItem.getPatientTestResultList())
                ;
    }

    public static TestItem toTestItem(TestItem testItem, TestItemDto testItemDto) {
        return testItem.setId(testItemDto.getId())
                .setItemId(testItemDto.getItemId())
                .setTestItemUid(testItemDto.getTestItemUid())
                .setServiceUnitId(testItemDto.getServiceUnitId())
                .setTestSampleSetup(testItemDto.getTestSampleSetup())
                .setItemName(testItem.getItemName())
                .setSampleId(testItemDto.getSampleId())
                .setTestSampleContainer(testItemDto.getTestSampleContainer())
                .setTestTemplate(testItemDto.getTestTemplate())
                .setTestTemplateId(testItemDto.getTestTemplateId())
                .setNormalReportTime(testItemDto.getNormalReportTime())
                .setUrgentReportTime(testItemDto.getUrgentReportTime())
                .setSampleCollectionNote(testItemDto.getSampleCollectionNote())
                .setAnalyzerAttributeAligningList(testItemDto.getAnalyzerAttributeAligningList())
                .setPatientTestDetailList(testItemDto.getPatientTestDetailList())
                .setPatientTestResultList(testItemDto.getPatientTestResultList())
                ;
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
}
