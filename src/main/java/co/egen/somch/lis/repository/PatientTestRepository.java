package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.PatientTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PatientTestRepository extends JpaRepository<PatientTest, String>, QuerydslPredicateExecutor<PatientTest> {

  Optional<PatientTest> findByInvoiceNcId(String invoiceNcId);

  Optional<PatientTest> findByInvoiceNcIdAndInvoiceId(String invoiceNcId, String id);
  Optional<PatientTest> findByInvoiceNcIdOrInvoiceId(String invoiceNcId, String id);
}
