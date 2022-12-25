package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.Analyzer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnalyzerRepository extends JpaRepository<Analyzer, String>,
        QuerydslPredicateExecutor<Analyzer> {
    List<Analyzer> findAllByEnabled(Boolean enabled);
    Optional<Analyzer> findByAnalyzerName(String analyzerName);
    Optional<Analyzer> findByIdNotContainingAndAnalyzerName(String id, String analyzerName);

    Optional<Analyzer> findFirstByAnalyzerName(String analyzerName);
    Optional<Analyzer> findFirstByAnalyzerUid(String analyzerUid);

}
