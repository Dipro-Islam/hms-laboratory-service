package co.egen.somch.lis.service.lisEmployeePrivilege;

import co.egen.somch.lis.dto.EmployeeDto;
import co.egen.somch.lis.dto.EmployeePrivilegeSearchDto;
import co.egen.somch.lis.dto.LisEmployeePrivilegeDto;

import java.util.List;

public interface LisEmployeePrivilegeService {
    LisEmployeePrivilegeDto saveLisEmployeePrivilege(LisEmployeePrivilegeDto lisEmployeePrivilegeDto);

    LisEmployeePrivilegeDto updateLisEmployeePrivilege(LisEmployeePrivilegeDto lisEmployeePrivilegeDto);

    void deleteLisEmployeePrivilege(String id);

    LisEmployeePrivilegeDto getLisEmployeePrivilege(String id);

    List<LisEmployeePrivilegeDto> getAllLisEmployeePrivilegeDetail();

    List<EmployeeDto> getEmployeeListByPrivilege(EmployeePrivilegeSearchDto employeePrivilegeSearchDto);

}
