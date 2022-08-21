package co.egen.somch.lis.service.MultiDepartment;


import co.egen.somch.lis.dto.MultiDepartmentDto;
import co.egen.somch.lis.repository.MultiDepartmentRepository;
import co.egen.somch.lis.service.transform.MultiDepartmentTransform;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Slf4j
@Service
public class MultiDepartmentServiceImpl implements MultiDepartmentService{

    private final MultiDepartmentRepository multiDepartmentRepository;

    @Override
    public MultiDepartmentDto getByMasterDepartmentId(String departmentId) {
        return MultiDepartmentTransform.toMultiDepartmentDto(new MultiDepartmentDto(),
                multiDepartmentRepository.findByMasterDepartmentId(departmentId).orElseThrow(RuntimeException::new));
    }
}
