package co.egen.somch.lis.service;

import co.egen.somch.lis.dto.AnalyzerSetupDto;
import co.egen.somch.lis.repository.DepartmentRepository;
import co.egen.somch.lis.service.common.EntityValidationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;

@Service
@Slf4j
@RequiredArgsConstructor
public class DepartmentService {

  private final EntityManager entityManager;
  private final DepartmentRepository departmentRepository;
  private final EntityValidationService entityValidationService;
  
  
  public AnalyzerSetupDto saveDepartment(AnalyzerSetupDto analyzerSetupDto) {
    return null;
  }
}
