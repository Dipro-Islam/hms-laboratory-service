
select * from lis_patient_test_detail where patient_test_id = (select id from lis_patient_test where invoice_ncid = 'V0123010000089');
select * from lis_sample_collection where patient_test_id = (select id from lis_patient_test where invoice_ncid = 'V0123010000089');

update lis_patient_test_detail set  sample_collection_id = null, status = 'PENDING', collected_at = null, collected_by = null, canceled= null
where patient_test_id = (select id from lis_patient_test where invoice_ncid = 'V0123010000089');

delete from lis_sample_collection where patient_test_id = (select id from lis_patient_test where invoice_ncid = 'V0123010000089');








