package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.MultiDepartment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MultiDepartmentRepository extends JpaRepository<MultiDepartment, Long>, QuerydslPredicateExecutor<MultiDepartment> {

    Optional<MultiDepartment> findByMasterDepartmentId(String masterDepartmentId);
}
