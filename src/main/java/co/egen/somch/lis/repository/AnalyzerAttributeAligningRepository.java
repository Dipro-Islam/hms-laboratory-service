package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.AnalyzerAttributeAligning;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface AnalyzerAttributeAligningRepository extends JpaRepository<AnalyzerAttributeAligning, String>, QuerydslPredicateExecutor<AnalyzerAttributeAligning> {
}
