package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.AnalyzerSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<AnalyzerSetup, String>,
	QuerydslPredicateExecutor<AnalyzerSetup> {
	
	List<AnalyzerSetup> findByEnabledTrue();

    //Page<AnalyzerSetup> findAllByStatus(Integer status, Pageable pageable);
   
}
