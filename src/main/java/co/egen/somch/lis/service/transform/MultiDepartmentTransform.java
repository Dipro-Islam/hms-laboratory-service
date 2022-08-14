package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.MultiDepartmentDto;
import co.egen.somch.lis.entity.MultiDepartment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class MultiDepartmentTransform {
    public static MultiDepartment toMultiDepartment(MultiDepartment multiDepartment, MultiDepartmentDto multiDepartmentDto) {
        return MultiDepartment
                .builder()
                .id(multiDepartmentDto.getId())
                .masterDepartmentId(multiDepartmentDto.getMasterDepartmentId())
                .secondary_department_id(multiDepartmentDto.getSecondary_department_id())
                .signatory_doctor_id(multiDepartment.getSignatory_doctor_id())
                .build();
    }

    public static MultiDepartmentDto toMultiDepartmentDto(MultiDepartmentDto multiDepartmentDto, MultiDepartment multiDepartment){
        return MultiDepartmentDto
                .builder()
                .id(multiDepartment.getId())
                .masterDepartmentId(multiDepartment.getMasterDepartmentId())
                .secondary_department_id(multiDepartment.getSecondary_department_id())
                .signatory_doctor_id(multiDepartment.getSignatory_doctor_id())
                .build();
    }

    public static List<MultiDepartmentDto> toMultiDepartmentDtoList(List<MultiDepartment> multiDepartmentList, List<MultiDepartmentDto> multiDepartmentDtoList) {
        multiDepartmentList.forEach(multiDepartment -> {
            multiDepartmentDtoList.add(toMultiDepartmentDto(new MultiDepartmentDto(), multiDepartment));
        });
        return multiDepartmentDtoList;
    }

    public static Page<MultiDepartmentDto> toMultiDepartmentDtoPage(Page<MultiDepartment> multiDepartmentPage, Pageable pageable) {
        List<MultiDepartmentDto> multiDepartmentDtoList = new ArrayList<>();
        return new PageImpl<>(toMultiDepartmentDtoList(multiDepartmentPage.getContent(), multiDepartmentDtoList), pageable, multiDepartmentPage.getTotalElements());
    }
}
