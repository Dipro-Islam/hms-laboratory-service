package co.egen.somch.lis.service.common;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.lis.entity.*;
import co.egen.somch.lis.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@Slf4j
@RequiredArgsConstructor
public class EntityValidationService {

    private final DepartmentRepository departmentRepository;

    public AnalyzerSetup validateDepartment(String id) {
        Objects.requireNonNull(id);
        return departmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("AnalyzerSetup not found with id: [%s]", id)));
    }

   

}
