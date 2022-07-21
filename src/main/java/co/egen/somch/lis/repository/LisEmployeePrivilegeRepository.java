package co.egen.somch.lis.repository;


import co.egen.somch.lis.entity.LisEmployeePrivilege;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface LisEmployeePrivilegeRepository extends JpaRepository<LisEmployeePrivilege, String>, QuerydslPredicateExecutor<LisEmployeePrivilege> {

}
