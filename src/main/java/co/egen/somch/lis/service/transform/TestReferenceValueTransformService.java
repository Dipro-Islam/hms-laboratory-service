package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestItemAttributeDto;
import co.egen.somch.lis.dto.TestReferenceValueDto;
import co.egen.somch.lis.entity.TestItemAttribute;
import co.egen.somch.lis.entity.TestReferenceValue;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class TestReferenceValueTransformService {
    public static TestReferenceValue toTestReferenceValue(TestReferenceValue testReferenceValue, TestReferenceValueDto testReferenceValueDto) {
        return testReferenceValue.setId(testReferenceValueDto.getId())
                .setGender(testReferenceValueDto.getGender())
                .setAnalyzerdtlNo(testReferenceValueDto.getAnalyzerdtlNo())
                .setHighAgeMm(testReferenceValueDto.getHighAgeMm())
                .setComparisonOperator(testReferenceValueDto.getComparisonOperator())
                .setLowAgeDd(testReferenceValueDto.getLowAgeDd())
                .setAgeGroup(testReferenceValueDto.getAgeGroup())
                .setLowAgeMm(testReferenceValueDto.getLowAgeMm())
                .setLowAgeYy(testReferenceValueDto.getLowAgeYy())
                .setHighAgeYy(testReferenceValueDto.getHighAgeYy())
                .setHighAgeMm(testReferenceValueDto.getHighAgeMm())
                .setHighAgeDd(testReferenceValueDto.getHighAgeDd())
                .setHighResult(testReferenceValueDto.getHighResult())
                .setTestItemAttribute(new TestItemAttribute().setId(testReferenceValueDto.getTestItemAttributeId()))
                .setLowResult(testReferenceValueDto.getLowResult())
                .setNormalResult(testReferenceValueDto.getNormalResult())
                .setRefGroupPkNo(testReferenceValueDto.getRefGroupPkNo())
                .setLowCriticalResult(testReferenceValueDto.getLowCriticalResult())
                .setHighCriticalResult(testReferenceValueDto.getHighCriticalResult())
                .setAnalyzerdtlNo(testReferenceValueDto.getAnalyzerdtlNo());
    }

    public static TestReferenceValueDto toTestReferenceValueDto(TestReferenceValueDto testReferenceValueDto, TestReferenceValue testReferenceValue) {
        return testReferenceValueDto.setId(testReferenceValue.getId())
                .setGender(testReferenceValue.getGender())
                .setAnalyzerdtlNo(testReferenceValue.getAnalyzerdtlNo())
                .setHighAgeMm(testReferenceValue.getHighAgeMm())
                .setComparisonOperator(testReferenceValue.getComparisonOperator())
                .setLowAgeDd(testReferenceValue.getLowAgeDd())
                .setLowAgeMm(testReferenceValue.getLowAgeMm())
                .setLowAgeYy(testReferenceValue.getLowAgeYy())
                .setAgeGroup(testReferenceValue.getAgeGroup())
                .setHighAgeYy(testReferenceValue.getHighAgeYy())
                .setHighAgeMm(testReferenceValue.getHighAgeMm())
                .setHighAgeDd(testReferenceValue.getHighAgeDd())
                .setHighResult(testReferenceValue.getHighResult())
                .setTestItemAttributeDto(new TestItemAttributeDto().setId(testReferenceValue.getTestItemAttributeId()))
                .setLowResult(testReferenceValue.getLowResult())
                .setNormalResult(testReferenceValue.getNormalResult())
                .setRefGroupPkNo(testReferenceValue.getRefGroupPkNo())
                .setLowCriticalResult(testReferenceValue.getLowCriticalResult())
                .setHighCriticalResult(testReferenceValue.getHighCriticalResult())
                .setAnalyzerdtlNo(testReferenceValue.getAnalyzerdtlNo());
    }

    public static List<TestReferenceValueDto> toTestReferenceValueDtoList(List<TestReferenceValue> testReferenceValueList, List<TestReferenceValueDto> testReferenceValueDtoList) {
        testReferenceValueList.forEach(testReferenceValue -> {
            testReferenceValueDtoList.add(toTestReferenceValueDto(new TestReferenceValueDto(), testReferenceValue));
        });
        return testReferenceValueDtoList;
    }

    public static Page<TestReferenceValueDto> toTestReferenceValueDtoPage(Page<TestReferenceValue> testReferenceValuePage, Pageable pageable) {
        return new PageImpl<>(toTestReferenceValueDtoList(testReferenceValuePage.getContent(), new ArrayList<>()), pageable, testReferenceValuePage.getTotalElements());
    }
}
