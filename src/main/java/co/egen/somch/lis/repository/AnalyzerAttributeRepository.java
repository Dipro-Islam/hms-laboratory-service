package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.AnalyzerAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

import java.util.List;
import java.util.Optional;

public interface AnalyzerAttributeRepository extends JpaRepository<AnalyzerAttribute,String>, QuerydslPredicateExecutor<AnalyzerAttribute> {
    List<AnalyzerAttribute> findAllByEnabled(Boolean enabled);

    Optional<AnalyzerAttribute> findByAnalyzerAttributeName(String analyzerAttributeName);

    Optional<AnalyzerAttribute> findByIdNotContainingAndAnalyzerAttributeName(String id, String analyzerAttributeName);

    Optional<AnalyzerAttribute> findFirstByAnalyzerAttributeCode(String analyzerAttributeCode);
    Optional<AnalyzerAttribute> findFirstByAnalyzerAttributeName(String analyzerAttributeName);

}
