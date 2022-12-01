package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.TestSample;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestSampleRepository extends JpaRepository<TestSample, String>,
        QuerydslPredicateExecutor<TestSample> {
    List<TestSample> findAllByEnabled(Boolean enabled);
    Optional<TestSample> findBySampleName(String sampleName);
}
