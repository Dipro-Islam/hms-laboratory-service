package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.PatientTestDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientTestDetailRepository extends JpaRepository<PatientTestDetail, String>, QuerydslPredicateExecutor<PatientTestDetail> {
    List<PatientTestDetail> findBySampleCollectionId(String sampleCollectionId);
}
