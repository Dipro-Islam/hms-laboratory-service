package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.TestSampleContainer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TestSampleContainerSetupRepository extends JpaRepository<TestSampleContainer, String>,
        QuerydslPredicateExecutor<TestSampleContainer> {

    Optional<TestSampleContainer> findBySampleContainerName(String name);
}
