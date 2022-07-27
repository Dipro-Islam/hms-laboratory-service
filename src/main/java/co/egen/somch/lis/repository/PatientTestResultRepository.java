package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.PatientTestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientTestResultRepository extends JpaRepository<PatientTestResult, String>, QuerydslPredicateExecutor<PatientTestResult> {

    Optional<List<PatientTestResult>> findPatientTestResultByPatientTestDetailId(String patientTestDetailId);
}
