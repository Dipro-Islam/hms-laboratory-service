package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.PatientTestResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientTestResultRepository extends JpaRepository<PatientTestResult, String>, QuerydslPredicateExecutor<PatientTestResult> {

    List<PatientTestResult> findPatientTestResultByPatientTestDetailId(String patientTestDetailId);
}
