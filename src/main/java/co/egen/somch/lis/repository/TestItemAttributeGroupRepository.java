package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.TestItemAttributeGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestItemAttributeGroupRepository extends JpaRepository<TestItemAttributeGroup, String>,
        QuerydslPredicateExecutor<TestItemAttributeGroup> {
        List<TestItemAttributeGroup> findAllByEnabled(Boolean enabled);

        Optional<TestItemAttributeGroup> findByAttributeGroupName(String attributeGroupName);
}
