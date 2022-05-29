package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.AnalyzerAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface AnalyzerAttributeRepository extends JpaRepository<AnalyzerAttribute,String>, QuerydslPredicateExecutor<AnalyzerAttribute> {
}
