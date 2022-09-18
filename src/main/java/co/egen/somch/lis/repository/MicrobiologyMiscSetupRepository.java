package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.MicrobiologyMiscSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface MicrobiologyMiscSetupRepository extends JpaRepository<MicrobiologyMiscSetup, String>, QuerydslPredicateExecutor<MicrobiologyMiscSetup> {

}
