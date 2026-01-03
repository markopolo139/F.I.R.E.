-- Units
INSERT INTO unit (id, name, location, latitude, longitude) VALUES 
(1, 'OSP Ceradz Dolny', 'Ceradz Dolny, Powstancow Wielkopolskich 8, 64-553', NULL, NULL),
(2, 'OSP Duszniki', 'Duszniki, Swietego Floriana 5, 64-550', NULL, NULL),
(3, 'OSP Bytyn', 'Bytyn, Lipowa 7, 64-542', NULL, NULL),
(4, 'OSP Podrzewie', 'Podrzewie, Dluga 41, 64-541', NULL, NULL);

-- Vehicles
-- 1-2 Unit 1
INSERT INTO vehicle (id, type, offroad_capability, unit_id) VALUES 
(1, 'GLBA', 'URBAN', 1),
(2, 'GCBA', 'CROSSROAD', 1),
-- 3-5 Unit 2
(3, 'GBA', 'URBAN', 2),
(4, 'GBA', 'CROSSROAD', 2),
(5, 'SLRt', 'URBAN', 2),
-- 6-7 Unit 3
(6, 'GCBA', 'URBAN', 3),
(7, 'GBA', 'URBAN', 3),
-- 8-9 Unit 4
(8, 'GBA', 'CROSSROAD', 4),
(9, 'SLRt', 'URBAN', 4);

-- Firefighters
-- Unit 1 (1-10)
INSERT INTO firefighter (id, unit_id) VALUES 
(1, 1), (2, 1), (3, 1), (4, 1), (5, 1), (6, 1), (7, 1), (8, 1), (9, 1), (10, 1),
-- Unit 2 (11-20)
(11, 2), (12, 2), (13, 2), (14, 2), (15, 2), (16, 2), (17, 2), (18, 2), (19, 2), (20, 2),
-- Unit 3 (21-30)
(21, 3), (22, 3), (23, 3), (24, 3), (25, 3), (26, 3), (27, 3), (28, 3), (29, 3), (30, 3),
-- Unit 4 (31-40)
(31, 4), (32, 4), (33, 4), (34, 4), (35, 4), (36, 4), (37, 4), (38, 4), (39, 4), (40, 4);

-- Firefighter Trainings
-- Pattern: KDR, KDR, KDR+KPP, KDR+KPP, KPP, KPP, KPP, -, -, -
-- Applied to each group of 10
INSERT INTO firefighter_training_types (firefighter_id, training_type) VALUES
-- Unit 1
(1, 'KDR'),
(2, 'KDR'),
(3, 'KDR'), (3, 'KPP'),
(4, 'KDR'), (4, 'KPP'),
(5, 'KPP'),
(6, 'KPP'),
(7, 'KPP'),
-- Unit 2
(11, 'KDR'),
(12, 'KDR'),
(13, 'KDR'), (13, 'KPP'),
(14, 'KDR'), (14, 'KPP'),
(15, 'KPP'),
(16, 'KPP'),
(17, 'KPP'),
-- Unit 3
(21, 'KDR'),
(22, 'KDR'),
(23, 'KDR'), (23, 'KPP'),
(24, 'KDR'), (24, 'KPP'),
(25, 'KPP'),
(26, 'KPP'),
(27, 'KPP'),
-- Unit 4
(31, 'KDR'),
(32, 'KDR'),
(33, 'KDR'), (33, 'KPP'),
(34, 'KDR'), (34, 'KPP'),
(35, 'KPP'),
(36, 'KPP'),
(37, 'KPP');

-- Incidents
INSERT INTO incident (id, is_false_alarm) VALUES
(1, false), (2, false), (3, false), (4, false), (5, false),
(6, false), (7, false), (8, false), (9, false), (10, false),
(11, false), (12, false), (13, false), (14, false), (15, false);

-- Deployments & Deployment Vehicles
-- Note: Simplified representation of the complex nested structure in IncidentMock

-- Incident 1
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(1, '2025-01-01T17:45:00', 1, 1),
(2, '2025-01-01T17:45:00', 1, 2);

INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(1, '2025-01-01T17:49:00', '2025-01-01T17:52:00', 1, 1), -- Unit 1, Vehicle 1
(2, '2025-01-01T17:48:00', '2025-01-01T18:02:00', 2, 5); -- Unit 2, Vehicle 5

INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(1, 1), (1, 3), (1, 5), (1, 6), (1, 8), (1, 9), -- Unit 1 FFs (IDs 1,3,5,6,8,9 mapped from 0,2,4,5,7,8)
(2, 11), (2, 12), (2, 13), (2, 15), (2, 16);    -- Unit 2 FFs (IDs 11,12,13,15,16 mapped from 10,11,12,14,15)

-- Incident 2
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(3, '2025-01-05T16:59:00', 2, 1);

INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(3, '2025-01-05T17:05:00', '2025-01-05T17:37:00', 3, 2); -- Unit 1, Vehicle 2

INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(3, 2), (3, 3), (3, 5), (3, 7), (3, 8), (3, 9);

-- Incident 3
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(4, '2025-02-10T06:17:00', 3, 1),
(5, '2025-02-10T06:17:00', 3, 2);

INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(4, '2025-02-10T06:23:00', '2025-02-10T08:04:00', 4, 1),
(5, '2025-02-10T06:21:00', '2025-02-10T08:08:00', 5, 5);

INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(4, 1), (4, 2), (4, 3), (4, 6), (4, 8), (4, 10),
(5, 11), (5, 12), (5, 13), (5, 14), (5, 19), (5, 20);

-- Incident 4
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(6, '2025-05-05T12:30:00', 4, 1),
(7, '2025-05-05T12:30:00', 4, 2),
(8, '2025-05-05T12:31:00', 4, 4),
(9, '2025-05-05T12:45:00', 4, 3);

INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(6, '2025-05-05T12:34:00', '2025-05-05T15:29:00', 6, 1),
(7, '2025-05-05T12:36:00', '2025-05-05T15:29:00', 6, 2), -- Deployment 6 has 2 vehicles
(8, '2025-05-05T12:33:00', '2025-05-05T15:35:00', 7, 3),
(9, '2025-05-05T12:35:00', '2025-05-05T15:35:00', 7, 4),
(10, '2025-05-05T12:36:00', '2025-05-05T15:33:00', 8, 8),
(11, '2025-05-05T12:47:00', '2025-05-05T15:31:00', 9, 6),
(12, '2025-05-05T12:53:00', '2025-05-05T15:31:00', 9, 7);

INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(6, 1), (6, 3), (6, 5), (6, 6), (6, 8), (6, 10),
(7, 2), (7, 4), (7, 7), (7, 9),
(8, 11), (8, 13), (8, 15), (8, 16), (8, 18),
(9, 12), (9, 14), (9, 17), (9, 19), (9, 20),
(10, 31), (10, 32), (10, 33), (10, 34), (10, 37),
(11, 22), (11, 23), (11, 25), (11, 26), (11, 29), (11, 30),
(12, 24), (12, 27), (12, 28);

-- Incident 5
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(10, '2025-06-26T22:02:00', 5, 1),
(11, '2025-06-26T22:02:00', 5, 2),
(12, '2025-06-26T22:02:00', 5, 4);

INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(13, '2025-06-26T22:06:00', '2025-06-06T00:38:00', 10, 2),
(14, '2025-06-26T22:06:00', '2025-06-06T00:18:00', 11, 3),
(15, '2025-06-26T22:06:00', '2025-06-06T05:33:00', 11, 4),
(16, '2025-06-26T22:06:00', '2025-06-06T00:25:00', 12, 8);

INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(13, 1), (13, 3), (13, 5), (13, 6), (13, 9), (13, 10),
(14, 11), (14, 13), (14, 15), (14, 16), (14, 18), (14, 20),
(15, 12), (15, 14), (15, 17), (15, 19),
(16, 31), (16, 32), (16, 33), (16, 35), (16, 37), (16, 39);

-- Incident 6
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(13, '2024-01-02T16:27:00', 6, 1);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(17, '2024-01-02T16:32:00', '2024-01-02T17:40:00', 13, 1);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(17, 1), (17, 2), (17, 4), (17, 6), (17, 8), (17, 10);

-- Incident 7
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(14, '2024-01-16T16:01:00', 7, 1),
(15, '2024-01-16T16:01:00', 7, 2);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(18, '2024-01-02T16:06:00', '2024-01-02T17:25:00', 14, 2),
(19, '2024-01-02T16:05:00', '2024-01-02T17:40:00', 15, 3);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(18, 1), (18, 3), (18, 4), (18, 6), (18, 8), (18, 9),
(19, 11), (19, 13), (19, 14), (19, 16), (19, 18), (19, 20);

-- Incident 8
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(16, '2024-03-01T21:23:00', 8, 1),
(17, '2024-03-01T21:23:00', 8, 2),
(18, '2024-03-01T21:20:00', 8, 4),
(19, '2024-03-01T21:20:00', 8, 3);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(20, '2024-03-01T21:29:00', '2024-03-01T22:29:00', 16, 2),
(21, '2024-03-01T21:25:00', '2024-03-01T22:30:00', 17, 3),
(22, '2024-03-01T21:28:00', '2024-03-01T22:30:00', 17, 4),
(23, '2024-03-01T21:23:00', '2024-03-01T22:59:00', 18, 8),
(24, '2024-03-01T21:24:00', '2024-03-01T22:55:00', 19, 6),
(25, '2024-03-01T21:25:00', '2024-03-01T22:55:00', 19, 7);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(20, 1), (20, 2), (20, 5), (20, 7), (20, 9), (20, 10),
(21, 11), (21, 12), (21, 14), (21, 16), (21, 18), (21, 19),
(22, 13), (22, 15), (22, 17), (22, 20),
(23, 31), (23, 32), (23, 33), (23, 35), (23, 37), (23, 38),
(24, 22), (24, 23), (24, 24), (24, 26), (24, 29),
(25, 21), (25, 25), (25, 27), (25, 28);

-- Incident 9
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(20, '2024-03-17T16:42:00', 9, 1),
(21, '2024-03-17T16:42:00', 9, 2),
(22, '2024-03-17T16:42:00', 9, 4),
(23, '2024-03-17T16:43:00', 9, 3);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(26, '2024-03-17T16:45:00', '2024-03-17T19:05:00', 20, 2),
(27, '2024-03-17T16:45:00', '2024-03-17T19:15:00', 21, 3),
(28, '2024-03-17T16:47:00', '2024-03-17T19:15:00', 21, 4),
(29, '2024-03-17T16:46:00', '2024-03-17T19:17:00', 22, 8),
(30, '2024-03-17T16:48:00', '2024-03-17T19:15:00', 23, 6);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(26, 1), (26, 5), (26, 7), (26, 9), (26, 10),
(27, 11), (27, 12), (27, 16), (27, 18), (27, 19),
(28, 13), (28, 15), (28, 17), (28, 20),
(29, 32), (29, 33), (29, 35), (29, 37), (29, 38), (29, 40),
(30, 21), (30, 22), (30, 23), (30, 24), (30, 28), (30, 29);

-- Incident 10
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(24, '2024-06-25T19:00:00', 10, 1),
(25, '2024-06-25T19:00:00', 10, 2);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(31, '2024-06-25T19:05:00', '2024-06-25T19:46:00', 24, 1),
(32, '2024-06-25T19:04:00', '2024-06-25T19:59:00', 25, 5);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(31, 1), (31, 2), (31, 3), (31, 7), (31, 8),
(32, 11), (32, 12), (32, 13), (32, 14), (32, 19);

-- Incident 11
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(26, '2024-07-11T09:47:00', 11, 1);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(33, '2024-07-11T09:55:00', '2024-07-11T10:29:00', 26, 1);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(33, 1), (33, 2), (33, 4), (33, 5), (33, 6), (33, 10);

-- Incident 12
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(27, '2024-11-14T11:55:00', 12, 1),
(28, '2024-11-14T11:55:00', 12, 2),
(29, '2024-11-14T11:55:00', 12, 4),
(30, '2024-11-14T11:59:00', 12, 3);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(34, '2024-11-14T12:04:00', '2024-11-14T16:01:00', 27, 2),
(35, '2024-11-14T11:58:00', '2024-11-14T16:10:00', 28, 3),
(36, '2024-11-14T12:02:00', '2024-11-14T16:10:00', 28, 4),
(37, '2024-11-14T11:59:00', '2024-11-14T16:15:00', 29, 8),
(38, '2024-11-14T12:07:00', '2024-11-14T16:23:00', 30, 6),
(39, '2024-11-14T12:10:00', '2024-11-14T16:23:00', 30, 7);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(34, 1), (34, 2), (34, 5), (34, 7), (34, 9), (34, 10),
(35, 11), (35, 12), (35, 16), (35, 18), (35, 19),
(36, 13), (36, 14), (36, 15), (36, 17), (36, 20),
(37, 32), (37, 34), (37, 35), (37, 37), (37, 38),
(38, 21), (38, 22), (38, 23), (38, 24),
(39, 25), (39, 26), (39, 27), (39, 28), (39, 30);

-- Incident 13
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(31, '2024-12-15T00:25:00', 13, 1);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(40, '2024-12-15T00:31:00', '2024-12-15T01:15:00', 31, 2);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(40, 1), (40, 2), (40, 5), (40, 7), (40, 10);

-- Incident 14
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(32, '2024-12-18T20:52:00', 14, 1),
(33, '2024-12-18T20:52:00', 14, 2),
(34, '2024-12-18T20:52:00', 14, 4);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(41, '2024-12-18T20:54:00', '2024-12-18T23:09:00', 32, 2),
(42, '2024-12-18T20:55:00', '2024-12-18T23:49:00', 33, 3),
(43, '2024-12-18T20:58:00', '2024-12-18T23:49:00', 33, 4),
(44, '2024-12-18T20:56:00', '2024-12-18T23:02:00', 34, 8);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(41, 1), (41, 4), (41, 5), (41, 6), (41, 8),
(42, 11), (42, 12), (42, 16), (42, 18), (42, 19),
(43, 13), (43, 15), (43, 17), (43, 20),
(44, 33), (44, 34), (44, 35), (44, 37), (44, 39), (44, 40);

-- Incident 15
INSERT INTO incident_deployment (id, alert_time, incident_id, unit_id) VALUES 
(35, '2024-12-22T09:55:00', 15, 1),
(36, '2024-12-22T09:55:00', 15, 2);
INSERT INTO incident_deployment_vehicles (id, departure_time, arrival_time, incident_deployment_id, vehicle_id) VALUES
(45, '2024-12-22T10:01:00', '2024-12-22T11:12:00', 35, 2),
(46, '2024-12-22T09:59:00', '2024-12-22T11:17:00', 36, 3);
INSERT INTO incident_deployment_vehicle_firefighters (incident_deployment_vehicle_id, firefighter_id) VALUES
(45, 1), (45, 2), (45, 4), (45, 5), (45, 6), (45, 7),
(46, 11), (46, 12), (46, 13), (46, 18), (46, 20);

