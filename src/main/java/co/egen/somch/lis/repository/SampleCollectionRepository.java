package co.egen.somch.lis.repository;

import co.egen.somch.lis.entity.SampleCollection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface SampleCollectionRepository extends JpaRepository<SampleCollection, String>,
  QuerydslPredicateExecutor<SampleCollection> {

    SampleCollection findByBarcodeUid(String barcode);
}
