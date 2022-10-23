INSERT INTO lis_test_sample (id, created_by, created_at, enabled, sample_name)
VALUES ('test-sample-101', 'system-generated', '2022-01-01 00:00:00.00000', true, 'SWAB'),
       ('test-sample-102', 'system-generated', '2022-05-26 16:28:42.00000', true, 'Plasma'),
       ('test-sample-103', 'system-generated', '2022-01-01 00:00:00.00000', true, 'SERUM'),
       ('test-sample-104', 'system-generated', '2022-01-01 00:00:00.00000', true, 'VAGINAL SWAB'),
       ('test-sample-105', 'system-generated', '2022-01-01 00:00:00.00000', true, 'NASAL SWAB'),
       ('test-sample-106', 'system-generated', '2022-01-01 00:00:00.00000', true, 'SYNOVIAL FLUID'),
       ('test-sample-107', 'system-generated', '2022-01-01 00:00:00.00000', true, 'ASCITIC FLUID'),
       ('test-sample-108', 'system-generated', '2022-01-01 00:00:00.00000', true, 'Catheter Tip'),
       ('test-sample-109', 'system-generated', '2022-01-01 00:00:00.00000', true, 'BLOOD'),
       ('test-sample-110', 'system-generated', '2022-01-01 00:00:00.00000', true, 'URINE');

INSERT INTO lis_test_sample_container (id, created_by, created_at, enabled, update_by, update_at,
                                              sample_container_name)
VALUES ('container-101', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, 'Urine Pot'),
       ('container-102', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, 'Plastic Pot'),
       ('container-103', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, '6" Tube'),
       ('container-104', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, 'Swab stick or slide'),
       ('container-105', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, 'Slide'),
       ('container-106', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, 'Red'),
       ('container-107', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, 'Purple'),
       ('container-108', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, 'White'),
       ('container-109', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, 'Violet'),
       ('container-110', 'system-generated', '2022-01-01 00:00:00.00000', true, NULL, NULL, 'Red & Blank');

