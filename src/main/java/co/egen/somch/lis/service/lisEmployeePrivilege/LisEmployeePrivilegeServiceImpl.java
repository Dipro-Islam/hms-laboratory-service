package co.egen.somch.lis.service.lisEmployeePrivilege;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.dto.EmployeeDto;
import co.egen.somch.lis.dto.EmployeePrivilegeSearchDto;
import co.egen.somch.lis.dto.LisEmployeePrivilegeDto;
import co.egen.somch.lis.entity.LisEmployeePrivilege;
import co.egen.somch.lis.entity.QLisEmployeePrivilege;
import co.egen.somch.lis.proxy.registration_service.dto.EmployeeSearchDto;
import co.egen.somch.lis.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.lis.repository.LisEmployeePrivilegeRepository;
import co.egen.somch.lis.service.transform.LisEmployeePrivilegeTransformService;
import com.querydsl.core.BooleanBuilder;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class LisEmployeePrivilegeServiceImpl implements LisEmployeePrivilegeService {
    private final LisEmployeePrivilegeRepository lisEmployeePrivilegeRepository;
    private final EntityManager entityManager;
    private final RegistrationSupport registrationSupport;

    @Override
    public LisEmployeePrivilegeDto saveLisEmployeePrivilege(LisEmployeePrivilegeDto lisEmployeePrivilegeDto) {
        LisEmployeePrivilege testItemAttributeGroup = LisEmployeePrivilegeTransformService.toLisEmployeePrivilege(new LisEmployeePrivilege(), lisEmployeePrivilegeDto);
        return LisEmployeePrivilegeTransformService.toLisEmployeePrivilegeDto(lisEmployeePrivilegeRepository.save(testItemAttributeGroup), new LisEmployeePrivilegeDto());
    }

    @Override
    public LisEmployeePrivilegeDto updateLisEmployeePrivilege(LisEmployeePrivilegeDto testItemAttributeGroupDto) {
        LisEmployeePrivilege testItemAttributeGroup = LisEmployeePrivilegeTransformService.toLisEmployeePrivilege(new LisEmployeePrivilege(), testItemAttributeGroupDto);
        return LisEmployeePrivilegeTransformService.toLisEmployeePrivilegeDto(lisEmployeePrivilegeRepository.save(testItemAttributeGroup), new LisEmployeePrivilegeDto());
    }

    @Override
    public void deleteLisEmployeePrivilege(String id) {
        lisEmployeePrivilegeRepository.deleteById(id);
    }

    @Override
    public LisEmployeePrivilegeDto getLisEmployeePrivilege(String id) {
        return LisEmployeePrivilegeTransformService.toLisEmployeePrivilegeDto(
                lisEmployeePrivilegeRepository.findById(id).orElseThrow(() -> new NotFoundException("Test Sample not found for id : " + id)),
                new LisEmployeePrivilegeDto());
    }

    @Override
    public List<LisEmployeePrivilegeDto> getAllLisEmployeePrivilegeDetail() {
        List<LisEmployeePrivilegeDto> LisEmployeePrivilegeRepositoryArrayList = new ArrayList<>();
        return LisEmployeePrivilegeTransformService.toLisEmployeePrivilegeDtoList(lisEmployeePrivilegeRepository.findAll(), LisEmployeePrivilegeRepositoryArrayList);
    }

    @Override
    public List<EmployeeDto> getEmployeeListByPrivilege(EmployeePrivilegeSearchDto employeePrivilegeSearchDto) {

        List<String> employeeIdList = new ArrayList<>();
        QLisEmployeePrivilege qLisEmployeePrivilege = QLisEmployeePrivilege.lisEmployeePrivilege;
        BooleanBuilder booleanBuilder = new BooleanBuilder();
        if (null != employeePrivilegeSearchDto.getVerifiedInd())
            booleanBuilder.and(qLisEmployeePrivilege.verifiedInd.eq(employeePrivilegeSearchDto.getVerifiedInd()));
        if (null != employeePrivilegeSearchDto.getSubmitedInd())
            booleanBuilder.and(qLisEmployeePrivilege.submitedInd.eq(employeePrivilegeSearchDto.getSubmitedInd()));
        if (null != employeePrivilegeSearchDto.getFinalizedInd())
            booleanBuilder.and(qLisEmployeePrivilege.finalizedInd.eq(employeePrivilegeSearchDto.getFinalizedInd()));
        Iterable<LisEmployeePrivilege> lisEmployeePrivileges = lisEmployeePrivilegeRepository.findAll(booleanBuilder);

        lisEmployeePrivileges.forEach(lisEmployeePrivilege -> {
            employeeIdList.add(lisEmployeePrivilege.getRegEmployeeId());
        });
        EmployeeSearchDto employeeSearchDto = new EmployeeSearchDto();
        employeeSearchDto.setEmployeeIdList(employeeIdList);
        registrationSupport.getEmployeeList(employeeSearchDto);
//        Page<co.egen.somch.common.dto.registration_service.EmployeeDto> employeeDtos = Objects.requireNonNull(registrationSupport.getEmployeeList(employeeSearchDto).getBody()).getData();
//        employeeDtos.getContent();
        return null;
    }

}
