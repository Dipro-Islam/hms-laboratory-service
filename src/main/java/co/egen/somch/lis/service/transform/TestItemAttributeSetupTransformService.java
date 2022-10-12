package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestItemAttributeDto;
import co.egen.somch.lis.entity.TestItemAttribute;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class TestItemAttributeSetupTransformService {
    public static TestItemAttributeDto toTestItemAttributeDto(TestItemAttribute testItemAttribute, TestItemAttributeDto testItemAttributeDto) {
        return testItemAttributeDto.setId(testItemAttribute.getId())
                .setTestItem(testItemAttribute.getTestItem())
                .setTestItemId(testItemAttribute.getTestItemId())
                .setAttributeSerialNo(testItemAttribute.getAttributeSerialNo())
                .setAttributeName(testItemAttribute.getAttributeName())
                .setAttributeGroupSerialNo(testItemAttribute.getAttributeGroupSerialNo())
                .setTestItemAttributeGroup(testItemAttribute.getTestItemAttributeGroup())
                .setDefaultValue(testItemAttribute.getDefaultValue())
                .setResultUnit(testItemAttribute.getResultUnit())
                .setNormalRange(testItemAttribute.getNormalRange())
                .setShowInd(testItemAttribute.getShowInd())
                .setHideResultInd(testItemAttribute.getHidePermanent());
    }

    public static TestItemAttribute toTestItemAttribute(TestItemAttribute testItemAttribute, TestItemAttributeDto testItemAttributeDto) {
        return testItemAttribute.setId(testItemAttributeDto.getId())
                .setTestItem(testItemAttributeDto.getTestItem())
                .setTestItemId(testItemAttributeDto.getTestItemId())
                .setAttributeSerialNo(testItemAttributeDto.getAttributeSerialNo())
                .setAttributeName(testItemAttributeDto.getAttributeName())
                .setAttributeGroupSerialNo(testItemAttributeDto.getAttributeGroupSerialNo())
                .setTestItemAttributeGroup(testItemAttributeDto.getTestItemAttributeGroup())
                .setDefaultValue(testItemAttributeDto.getDefaultValue())
                .setResultUnit(testItemAttributeDto.getResultUnit())
                .setNormalRange(testItemAttributeDto.getNormalRange())
                .setShowInd(testItemAttributeDto.getShowInd())
                .setHidePermanent(testItemAttributeDto.getHideResultInd());

    }

    public static List<TestItemAttributeDto> toTestItemDtoList(List<TestItemAttribute> testItemAttributeList, List<TestItemAttributeDto> testItemAttributeDtoList) {
        testItemAttributeList.forEach(testItemAttribute -> {
            testItemAttributeDtoList.add(toTestItemAttributeDto(testItemAttribute, new TestItemAttributeDto()));
        });
        return testItemAttributeDtoList;
    }

    public static Page<TestItemAttributeDto> toTestItemDtoPage(Page<TestItemAttribute> testItemAttributePage, Pageable pageable) {
        List<TestItemAttributeDto> attributeDtoArrayList = new ArrayList<>();
        return new PageImpl<>(toTestItemDtoList(testItemAttributePage.getContent(), attributeDtoArrayList), pageable, testItemAttributePage.getTotalElements());
    }
}
