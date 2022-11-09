INSERT INTO lis_room (id, created_by, created_at, enabled, department_id, department_name, gender_id, gender_name,
is_default, room_capacity, room_id, room_name)
VALUES
('room-1', 'employee-0', NOW(), true, 'a9347df6-7400-420d-9b00-c5acdd93f595', 'Biochemistry',         'dd93f1b8-a21b-432d-a53c-d4c63370794d', 'Female', true, '2', 'medicine-101', 'Medicine-101'),
('room-2', 'employee-0', NOW(), true, '1f9ad7a0-fb4d-4acc-bd5f-1428ddefa847', 'Transfusion Medicine', 'aea2af7c-1463-47c6-8889-649f7bd866a2', 'Male', false, '34', 'medicine-102', 'Medicine-102');