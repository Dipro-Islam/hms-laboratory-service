select
    --ptd.id,
    ptd.department_id,
    ptd.department_name,
    --ptd.created_at,
    --ptd.status,
    -- ptd.test_item_id,
    -- ti.id,
    ti.name,
    ti.department_id,
    ti.department_name,
    pt.invoice_ncid
from lis_patient_test_detail ptd
         left join lis_test_item ti on ti.id = ptd.test_item_id
         left join lis_patient_test pt on pt.id = ptd.patient_test_id
order by ptd.created_at desc