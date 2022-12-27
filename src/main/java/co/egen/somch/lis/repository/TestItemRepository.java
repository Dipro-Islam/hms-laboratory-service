package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.TestItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TestItemRepository extends JpaRepository<TestItem, String>, QuerydslPredicateExecutor<TestItem> {
    Optional<List<TestItem>> findAllByEnabled(boolean enabled);
    Optional<TestItem> findByNameEqualsIgnoreCase(String name);
    Optional<TestItem> findByCodeEqualsIgnoreCase(String code);
    Optional<TestItem> findByNameAndCodeEqualsIgnoreCase(String itemName, String code);
}
