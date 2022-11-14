INSERT INTO lis_s_testreferencevalue (id, created_by, created_at, enabled, age_group, analyzerdtl_no, comparison_operator, gender,
high_age_dd, high_age_mm, high_age_yy, high_critical_result, high_result, low_age_dd, low_age_mm, low_age_yy, low_critical_result,
low_result, normal_result, ref_group_pk_no, lis_test_attribute_id)
VALUES
(1000100, null, NOW(), true, null, 0, 'BETWEEN', 'B', 0, 0, 0, 0, 40, 0, 0, 0, 0, 20, '20 - 40 %', 4, 'test-item-attribute-0'),
(1000101, null, NOW(), true, null, 0, 'BETWEEN', 'B', 0, 0, 0, 0, 10, 0, 0, 0, 0, 2, '02-10 %', 4, 'test-item-attribute-1'),
(1000102, null, NOW(), true, null, 0, 'BETWEEN', 'B', 0, 0, 0, 0, 32, 0, 0, 0, 0, 27, '27.0-32.0 pg', 1, 'test-item-attribute-2'),
(1000103, null, NOW(), true, null, 0, 'BETWEEN', 'B', 0, 0, 0, 0, null, 0, 0, 0, 0, null, 'Male: 13- 17, Female: 12 - 15 g/dL', null, 'test-item-attribute-3'),
(1000104, null, NOW(), true, null, 0, '<', 'B', 0, 0, 0, 0, 0, 0, 0, 0, 0, 30, 'Male: 0-10, Female: 0-20 mm in 1st hr', null, 'test-item-attribute-4'),
(1000105, null, NOW(), true, null, 0, 'BETWEEN', 'B', 0, 0, 0, 0, 80, 0, 0, 0, 0, 40, '40 - 80 %', null, 'test-item-attribute-5'),
(1000106, null, NOW(), true, null, 0, '', 'B', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, '6 - 9 min', 1, 'test-item-attribute-6'),
(1000107, null, NOW(), true, null, 0, '', 'B', 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, '7 - 11 fL', 1, 'test-item-attribute-7'),
(1000108, null, NOW(), true, null, 0, 'BETWEEN', 'B', 0, 0, 0, 0, 6, 0, 0, 0, 0, 1, '01-06 %', 4, 'test-item-attribute-8');
