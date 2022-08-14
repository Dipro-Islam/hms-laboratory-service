package co.egen.somch.lis.service.MultiDepartment;

import co.egen.somch.lis.dto.MultiDepartmentDto;

public interface MultiDepartmentService {

    MultiDepartmentDto getByMasterDepartmentId(String departmentId);
}
