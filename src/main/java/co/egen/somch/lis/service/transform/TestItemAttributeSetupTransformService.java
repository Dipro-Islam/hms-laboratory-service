package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.TestItemAttributeDto;
import co.egen.somch.lis.dto.TestItemAttributeGroupDto;
import co.egen.somch.lis.dto.TestItemDto;
import co.egen.somch.lis.entity.TestItem;
import co.egen.somch.lis.entity.TestItemAttribute;
import co.egen.somch.lis.entity.TestItemAttributeGroup;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class TestItemAttributeSetupTransformService {
    public static TestItemAttributeDto toTestItemAttributeDto(TestItemAttribute testItemAttribute, TestItemAttributeDto testItemAttributeDto) {
        return testItemAttributeDto.setId(testItemAttribute.getId())
                .setTestItemDto(new TestItemDto().setId(testItemAttribute.getTestItemId()))
                .setTestItemId(testItemAttribute.getTestItemId())
                .setAttributeSerialNo(testItemAttribute.getAttributeSerialNo())
                .setAttributeName(testItemAttribute.getAttributeName())
                .setAttributeGroupSerialNo(testItemAttribute.getAttributeGroupSerialNo())
                .setTestItemAttributeGroupDto(new TestItemAttributeGroupDto().setId(testItemAttribute.getTestItemAttributeGroupId()))
                .setDefaultValue(testItemAttribute.getDefaultValue())
                .setResultUnit(testItemAttribute.getResultUnit())
                .setNormalRange(testItemAttribute.getNormalRange())
                .setShowInd(testItemAttribute.getShowInd())
                .setGroupInd(testItemAttribute.getGroupInd())
                .setEnabled(testItemAttribute.getEnabled())
                .setMeasurementUnit(testItemAttribute.getMeasurementUnit())
                ;
    }

    public static TestItemAttribute toTestItemAttribute(TestItemAttribute testItemAttribute, TestItemAttributeDto testItemAttributeDto) {
        return testItemAttribute.setId(testItemAttributeDto.getId())
                .setTestItem(new TestItem().setId(testItemAttributeDto.getTestItemId()))
                .setTestItemId(testItemAttributeDto.getTestItemId())
                .setTestItemName(testItemAttributeDto.getTestItemName())
                .setAttributeSerialNo(testItemAttributeDto.getAttributeSerialNo())
                .setAttributeName(testItemAttributeDto.getAttributeName())
                .setAttributeGroupSerialNo(testItemAttributeDto.getAttributeGroupSerialNo())
                .setTestItemAttributeGroup(StringUtils.isNotBlank(testItemAttributeDto.getTestItemAttributeGroupId()) ?
                        new TestItemAttributeGroup().setId(testItemAttributeDto.getTestItemAttributeGroupId()) : null)
                .setDefaultValue(testItemAttributeDto.getDefaultValue())
                .setResultUnit(testItemAttributeDto.getResultUnit())
                .setMeasurementUnit(testItemAttributeDto.getMeasurementUnit())
                .setNormalRange(testItemAttributeDto.getNormalRange())
                .setShowInd(testItemAttributeDto.getShowInd())
                .setGroupInd(testItemAttributeDto.getGroupInd());

    }

    public static TestItemAttributeDto toTestItemAttributeDto( TestItemAttribute testItemAttribute) {
        return new TestItemAttributeDto().setId(testItemAttribute.getId())
                .setTestItemDto(Objects.nonNull(testItemAttribute.getTestItem()) ? new TestItemDto()
                        .setId(testItemAttribute.getTestItemId()) : null)
                .setTestItemId(testItemAttribute.getTestItemId())
                .setTestItemName(testItemAttribute.getTestItemName())
                .setAttributeSerialNo(testItemAttribute.getAttributeSerialNo())
                .setAttributeName(testItemAttribute.getAttributeName())
                .setAttributeGroupSerialNo(testItemAttribute.getAttributeGroupSerialNo())
                .setTestItemAttributeGroupDto(Objects.nonNull(testItemAttribute.getTestItemAttributeGroupId()) ?
                        new TestItemAttributeGroupDto().setId(testItemAttribute.getTestItemAttributeGroupId()) : null)
                .setDefaultValue(testItemAttribute.getDefaultValue())
                .setResultUnit(testItemAttribute.getResultUnit())
                .setMeasurementUnit(testItemAttribute.getMeasurementUnit())
                .setNormalRange(testItemAttribute.getNormalRange())
                .setShowInd(testItemAttribute.getShowInd())
                .setGroupInd(testItemAttribute.getGroupInd());

    }

    public static List<TestItemAttributeDto> toTestItemDtoList(List<TestItemAttribute> testItemAttributeList, List<TestItemAttributeDto> testItemAttributeDtoList) {
        testItemAttributeList.forEach(testItemAttribute -> {
            testItemAttributeDtoList.add(toTestItemAttributeDto(testItemAttribute, new TestItemAttributeDto()));
        });
        return testItemAttributeDtoList;
    }

    public static List<TestItemAttributeDto> toTestAttributeDtoList( List<TestItemAttribute> testItemAttributeList) {
        return testItemAttributeList.parallelStream().map(e -> toTestItemAttributeDto(e)).collect(Collectors.toList());
    }

}
