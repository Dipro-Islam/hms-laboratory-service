package co.egen.somch.lis.service.transform;

import co.egen.somch.lis.dto.LisEmployeePrivilegeDto;
import co.egen.somch.lis.entity.LisEmployeePrivilege;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;

public class LisEmployeePrivilegeTransformService {
    public static LisEmployeePrivilegeDto toLisEmployeePrivilegeDto(LisEmployeePrivilege lisEmployeePrivilege, LisEmployeePrivilegeDto lisEmployeePrivilegeDto) {
        return lisEmployeePrivilegeDto.setId(lisEmployeePrivilege.getId())
                .setEnabled(lisEmployeePrivilege.getEnabled())
                .setCreatedAt(lisEmployeePrivilege.getCreatedAt())
                .setCreatedBy(lisEmployeePrivilege.getCreatedBy())
                .setRegEmployeeId(lisEmployeePrivilege.getRegEmployeeId())
                .setVerifiedInd(lisEmployeePrivilege.getVerifiedInd())
                .setFinalizedInd(lisEmployeePrivilege.getFinalizedInd())
                .setSubmitedInd(lisEmployeePrivilege.getSubmitedInd())
                .setUpdateAt(lisEmployeePrivilege.getUpdateAt())
                .setUpdateBy(lisEmployeePrivilege.getUpdateBy());
    }

    public static LisEmployeePrivilege toLisEmployeePrivilege(LisEmployeePrivilege lisEmployeePrivilege, LisEmployeePrivilegeDto lisEmployeePrivilegeDto) {
        return lisEmployeePrivilege.setId(lisEmployeePrivilegeDto.getId())
                .setEnabled(lisEmployeePrivilegeDto.getEnabled())
                .setCreatedAt(lisEmployeePrivilegeDto.getCreatedAt())
                .setCreatedBy(lisEmployeePrivilegeDto.getCreatedBy())
                .setRegEmployeeId(lisEmployeePrivilegeDto.getRegEmployeeId())
                .setVerifiedInd(lisEmployeePrivilegeDto.getVerifiedInd())
                .setFinalizedInd(lisEmployeePrivilegeDto.getFinalizedInd())
                .setSubmitedInd(lisEmployeePrivilegeDto.getSubmitedInd())
                .setUpdateAt(lisEmployeePrivilegeDto.getUpdateAt())
                .setUpdateBy(lisEmployeePrivilegeDto.getUpdateBy());
    }

    public static List<LisEmployeePrivilegeDto> toLisEmployeePrivilegeDtoList(List<LisEmployeePrivilege> lisEmployeePrivilegeList, List<LisEmployeePrivilegeDto> lisEmployeePrivilegeDtoList) {
        lisEmployeePrivilegeList.forEach(testSampleContainer -> {
            lisEmployeePrivilegeDtoList.add(toLisEmployeePrivilegeDto(testSampleContainer, new LisEmployeePrivilegeDto()));
        });
        return lisEmployeePrivilegeDtoList;
    }

    public static Page<LisEmployeePrivilegeDto> toTestSampleContainerPage(Page<LisEmployeePrivilege> lisEmployeePrivilegePage, Pageable pageable) {
        List<LisEmployeePrivilegeDto> lisEmployeePrivilegeDtos = new ArrayList<>();
        return new PageImpl<>(toLisEmployeePrivilegeDtoList(lisEmployeePrivilegePage.getContent(), lisEmployeePrivilegeDtos), pageable, lisEmployeePrivilegePage.getTotalElements());
    }
}
