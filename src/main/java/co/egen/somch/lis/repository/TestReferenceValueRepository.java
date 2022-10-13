package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.TestReferenceValue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestReferenceValueRepository extends JpaRepository<TestReferenceValue, String>, QuerydslPredicateExecutor<TestReferenceValue> {

    List<TestReferenceValue> findAllByEnabled(Boolean enabled);

    List<TestReferenceValue> findAllByTestItemAttributeId(String testItemAttributeId);
}
