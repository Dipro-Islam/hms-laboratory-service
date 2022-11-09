INSERT INTO lis_test_template (id, created_by, created_at, enabled, interpretation, parent_id, report_comment, report_print_file,
report_title, result_entry_form, template_description, template_name, test_method)
VALUES
('test-template-0', 'employee=0', NOW(), true, null, null, null, null, 'biochemistry', null, 'Group Biochemistry', 'biochemistry', null),
('test-template-1', 'employee=0', NOW(), true, null, null, null, null, 'pathology', null, 'Urine R/M/E', 'Urine R/M/E', null),
('test-template-2', 'employee=0', NOW(), true, null, null, null, null, 'serology', null, '4 Col (Ser & Imm)', 'serology', 'serology'),
('test-template-3', 'employee=0', NOW(), true, null, '1002', null, null, 'biochemistry', null, 'biochemistry1', 'biochemistry1', null),
('test-template-4', 'employee=0', NOW(), true, null, '1018', null, null, 'serology1', null, 'Ser-No Heading (Attribute+Result)', 'Ser-No Heading (Attribute+Result)', null),
('test-template-5', 'employee=0', NOW(), true, null, '1023555', null, null, 'Histopathology', null, 'Histopathology', 'Histopathology1', 'Histopathology'),
('test-template-6', 'employee=0', NOW(), true, null, '2', null, null, 'Microbiology', null, 'Microbiology1', 'Microbiology1', null),
('test-template-7', 'employee=0', NOW(), true, null, null, null, null, 'Microbiology', null, 'microbiology', 'microbiology', null),
('test-template-8', 'employee=0', NOW(), true, null, '1', null, null, 'serology', null, 'Ser-No Heading (Attribute+Result)', 'Ser-No Heading (Attribute+Result)', null);