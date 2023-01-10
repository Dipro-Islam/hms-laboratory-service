package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.TestTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TestTemplateRepository extends JpaRepository<TestTemplate, String>,
        QuerydslPredicateExecutor<TestTemplate> {

    Optional<TestTemplate> findByTemplateName(String name);
    Optional<TestTemplate> findByReportTemplateEnumKey(String name);

}
