package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.PatientTestResultLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientTestResultLogRepository extends JpaRepository<PatientTestResultLog, String>, QuerydslPredicateExecutor<PatientTestResultLog> {
}
