package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.TestItemAttribute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TestItemAttributeRepository extends JpaRepository<TestItemAttribute, String>, QuerydslPredicateExecutor<TestItemAttribute> {
    Optional<TestItemAttribute> findByAttributeNameAndTestItemId(String attributeName, String testItemId);
}
