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

public class TestItemAttributeSetupTransformService {
    public static TestItemAttributeDto toTestItemAttributeDto(TestItemAttribute testItemAttribute, TestItemAttributeDto testItemAttributeDto) {
        return testItemAttributeDto.setId(testItemAttribute.getId())
                .setTestItemDto(new TestItemDto().setId(testItemAttribute.getTestItemId()))
                .setTestItemId(testItemAttribute.getTestItemId())
                .setAttributeSerialNo(testItemAttribute.getAttributeSerialNo())
                .setAttributeName(testItemAttribute.getAttributeName())
                .setAttributeGroupSerialNo(testItemAttribute.getAttributeGroupSerialNo())
                .setTestItemAttributeGroupDto(new TestItemAttributeGroupDto().setId(testItemAttribute.getAttributeGroupId()))
                .setDefaultValue(testItemAttribute.getDefaultValue())
                .setResultUnit(testItemAttribute.getResultUnit())
                .setNormalRange(testItemAttribute.getNormalRange())
                .setShowInd(testItemAttribute.getShowInd())
                .setGraphInd(testItemAttribute.getGraphInd())
                .setEnabled(testItemAttribute.getEnabled())
                .setMeasurementUnit(testItemAttribute.getMeasurementUnit())
                .setHidePermanent(testItemAttribute.getHidePermanent());
    }

    public static TestItemAttribute toTestItemAttribute(TestItemAttribute testItemAttribute, TestItemAttributeDto testItemAttributeDto) {
        return testItemAttribute.setId(testItemAttributeDto.getId())
                .setTestItem(new TestItem().setId(testItemAttributeDto.getTestItemId()))
                .setTestItemId(testItemAttributeDto.getTestItemId())
                .setAttributeSerialNo(testItemAttributeDto.getAttributeSerialNo())
                .setAttributeName(testItemAttributeDto.getAttributeName())
                .setAttributeGroupSerialNo(testItemAttributeDto.getAttributeGroupSerialNo())
                .setTestItemAttributeGroup(StringUtils.isNotBlank(testItemAttributeDto.getAttributeGroupId()) ? new TestItemAttributeGroup().setId(testItemAttributeDto.getAttributeGroupId()) : null)
                .setDefaultValue(testItemAttributeDto.getDefaultValue())
                .setResultUnit(testItemAttributeDto.getResultUnit())
                .setMeasurementUnit(testItemAttributeDto.getMeasurementUnit())
                .setNormalRange(testItemAttributeDto.getNormalRange())
                .setShowInd(testItemAttributeDto.getShowInd())
                .setGraphInd(testItemAttributeDto.getGraphInd())
                .setHidePermanent(testItemAttributeDto.getHidePermanent());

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
