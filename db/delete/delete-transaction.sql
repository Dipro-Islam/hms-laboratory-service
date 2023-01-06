--transaction
delete from lis_patient_test_result where id <> '' ;
delete from lis_microbiology_result where id <> '';
delete from lis_patient_test_detail where id <> '';
delete from lis_sample_collection where id <> '';
delete from lis_patient_test where id <> '';

--setup