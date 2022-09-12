package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.MicrobiologyResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface MicrobiologyResultRepository extends JpaRepository<MicrobiologyResult, String>, QuerydslPredicateExecutor<MicrobiologyResult> {

}
