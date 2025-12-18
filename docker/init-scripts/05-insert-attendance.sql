-- Insert Mock Attendance Records
-- Last 30 days of attendance for teachers
-- Mix of PRESENT, ABSENT, LATE statuses
-- Mix of SELF and ADMIN marking types

USE teacher_attendance;

-- Helper: Get dates for last 30 days (we'll insert sample data)
-- Colombo Teachers (user_id 5-8) attendance for last 10 days

-- Teacher 1 Colombo (user_id=5, marked_by self=5 and admin=2)
INSERT INTO attendance_records (user_id, attendance_date, status, check_in_time, check_out_time, marked_by, marking_type, notes) VALUES
(5, DATE_SUB(CURDATE(), INTERVAL 9 DAY), 'PRESENT', '08:00:00', '12:00:00', 5, 'SELF', 'On time'),
(5, DATE_SUB(CURDATE(), INTERVAL 8 DAY), 'PRESENT', '08:05:00', '12:00:00', 5, 'SELF', NULL),
(5, DATE_SUB(CURDATE(), INTERVAL 7 DAY), 'ABSENT', NULL, NULL, 2, 'ADMIN', 'Did not attend'),
(5, DATE_SUB(CURDATE(), INTERVAL 6 DAY), 'LATE', '09:15:00', '12:00:00', 5, 'SELF', 'Traffic delay'),
(5, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'PRESENT', '07:55:00', '12:00:00', 5, 'SELF', NULL),
(5, DATE_SUB(CURDATE(), INTERVAL 4 DAY), 'PRESENT', '08:00:00', '12:00:00', 5, 'SELF', NULL),
(5, DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'PRESENT', '08:10:00', '12:00:00', 5, 'SELF', NULL),
(5, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'PRESENT', '08:00:00', '11:30:00', 5, 'SELF', NULL),
(5, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'ABSENT', NULL, NULL, 2, 'ADMIN', 'Sick leave'),
(5, CURDATE(), 'PRESENT', '08:00:00', NULL, 5, 'SELF', 'Currently attending');

-- Teacher 2 Colombo (user_id=6)
INSERT INTO attendance_records (user_id, attendance_date, status, check_in_time, check_out_time, marked_by, marking_type, notes) VALUES
(6, DATE_SUB(CURDATE(), INTERVAL 9 DAY), 'PRESENT', '08:00:00', '12:00:00', 6, 'SELF', NULL),
(6, DATE_SUB(CURDATE(), INTERVAL 8 DAY), 'LATE', '08:30:00', '12:00:00', 6, 'SELF', 'Personal matter'),
(6, DATE_SUB(CURDATE(), INTERVAL 7 DAY), 'PRESENT', '08:00:00', '12:00:00', 6, 'SELF', NULL),
(6, DATE_SUB(CURDATE(), INTERVAL 6 DAY), 'PRESENT', '07:50:00', '12:00:00', 6, 'SELF', NULL),
(6, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'PRESENT', '08:00:00', '12:00:00', 6, 'SELF', NULL),
(6, DATE_SUB(CURDATE(), INTERVAL 4 DAY), 'PRESENT', '08:00:00', '12:00:00', 6, 'SELF', NULL),
(6, DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'ABSENT', NULL, NULL, 3, 'ADMIN', 'Family emergency'),
(6, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'PRESENT', '08:00:00', '12:00:00', 6, 'SELF', NULL),
(6, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'PRESENT', '08:00:00', '12:00:00', 6, 'SELF', NULL),
(6, CURDATE(), 'PRESENT', '08:00:00', NULL, 6, 'SELF', NULL);

-- Teacher 3 Colombo (user_id=7)
INSERT INTO attendance_records (user_id, attendance_date, status, check_in_time, check_out_time, marked_by, marking_type, notes) VALUES
(7, DATE_SUB(CURDATE(), INTERVAL 9 DAY), 'PRESENT', '08:00:00', '12:00:00', 7, 'SELF', NULL),
(7, DATE_SUB(CURDATE(), INTERVAL 8 DAY), 'PRESENT', '08:00:00', '12:00:00', 7, 'SELF', NULL),
(7, DATE_SUB(CURDATE(), INTERVAL 7 DAY), 'PRESENT', '08:00:00', '12:00:00', 7, 'SELF', NULL),
(7, DATE_SUB(CURDATE(), INTERVAL 6 DAY), 'HALF_DAY', '08:00:00', '10:00:00', 4, 'ADMIN', 'Left early'),
(7, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'PRESENT', '08:00:00', '12:00:00', 7, 'SELF', NULL),
(7, DATE_SUB(CURDATE(), INTERVAL 4 DAY), 'PRESENT', '08:00:00', '12:00:00', 7, 'SELF', NULL),
(7, DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'PRESENT', '08:00:00', '12:00:00', 7, 'SELF', NULL),
(7, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'LATE', '09:00:00', '12:00:00', 7, 'SELF', 'Vehicle breakdown'),
(7, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'PRESENT', '08:00:00', '12:00:00', 7, 'SELF', NULL),
(7, CURDATE(), 'PRESENT', '08:00:00', NULL, 7, 'SELF', NULL);

-- Teacher 4 Colombo (user_id=8)
INSERT INTO attendance_records (user_id, attendance_date, status, check_in_time, check_out_time, marked_by, marking_type, notes) VALUES
(8, DATE_SUB(CURDATE(), INTERVAL 9 DAY), 'ABSENT', NULL, NULL, 2, 'ADMIN', 'No notice'),
(8, DATE_SUB(CURDATE(), INTERVAL 8 DAY), 'PRESENT', '08:00:00', '12:00:00', 8, 'SELF', NULL),
(8, DATE_SUB(CURDATE(), INTERVAL 7 DAY), 'PRESENT', '08:00:00', '12:00:00', 8, 'SELF', NULL),
(8, DATE_SUB(CURDATE(), INTERVAL 6 DAY), 'PRESENT', '08:00:00', '12:00:00', 8, 'SELF', NULL),
(8, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'ABSENT', NULL, NULL, 4, 'ADMIN', 'Called in sick'),
(8, DATE_SUB(CURDATE(), INTERVAL 4 DAY), 'PRESENT', '08:00:00', '12:00:00', 8, 'SELF', NULL),
(8, DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'PRESENT', '08:00:00', '12:00:00', 8, 'SELF', NULL),
(8, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'PRESENT', '08:00:00', '12:00:00', 8, 'SELF', NULL),
(8, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'LATE', '08:45:00', '12:00:00', 8, 'SELF', 'Overslept'),
(8, CURDATE(), 'PRESENT', '08:00:00', NULL, 8, 'SELF', NULL);

-- Kandy Teachers (user_id 12-15) - shorter sample
INSERT INTO attendance_records (user_id, attendance_date, status, check_in_time, check_out_time, marked_by, marking_type, notes) VALUES
-- Teacher 1 Kandy (user_id=12)
(12, DATE_SUB(CURDATE(), INTERVAL 6 DAY), 'PRESENT', '08:00:00', '12:00:00', 12, 'SELF', NULL),
(12, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'PRESENT', '08:00:00', '12:00:00', 12, 'SELF', NULL),
(12, DATE_SUB(CURDATE(), INTERVAL 4 DAY), 'ABSENT', NULL, NULL, 9, 'ADMIN', 'Temple duty'),
(12, DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'PRESENT', '08:00:00', '12:00:00', 12, 'SELF', NULL),
(12, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'PRESENT', '08:00:00', '12:00:00', 12, 'SELF', NULL),
(12, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'PRESENT', '08:00:00', '12:00:00', 12, 'SELF', NULL),
(12, CURDATE(), 'LATE', '08:20:00', NULL, 12, 'SELF', 'Heavy rain'),

-- Teacher 2 Kandy (user_id=13)
(13, DATE_SUB(CURDATE(), INTERVAL 6 DAY), 'PRESENT', '08:00:00', '12:00:00', 13, 'SELF', NULL),
(13, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'LATE', '08:30:00', '12:00:00', 13, 'SELF', NULL),
(13, DATE_SUB(CURDATE(), INTERVAL 4 DAY), 'PRESENT', '08:00:00', '12:00:00', 13, 'SELF', NULL),
(13, DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'PRESENT', '08:00:00', '12:00:00', 13, 'SELF', NULL),
(13, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'ABSENT', NULL, NULL, 10, 'ADMIN', 'Medical appointment'),
(13, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'PRESENT', '08:00:00', '12:00:00', 13, 'SELF', NULL),
(13, CURDATE(), 'PRESENT', '08:00:00', NULL, 13, 'SELF', NULL);

-- Galle Teachers (user_id 18-20) - brief sample
INSERT INTO attendance_records (user_id, attendance_date, status, check_in_time, check_out_time, marked_by, marking_type, notes) VALUES
-- Teacher 1 Galle (user_id=18)
(18, DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'PRESENT', '08:00:00', '12:00:00', 18, 'SELF', NULL),
(18, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'PRESENT', '08:00:00', '12:00:00', 18, 'SELF', NULL),
(18, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'ABSENT', NULL, NULL, 16, 'ADMIN', 'Transport strike'),
(18, CURDATE(), 'PRESENT', '08:00:00', NULL, 18, 'SELF', NULL),

-- Teacher 2 Galle (user_id=19)
(19, DATE_SUB(CURDATE(), INTERVAL 3 DAY), 'PRESENT', '08:00:00', '12:00:00', 19, 'SELF', NULL),
(19, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'LATE', '08:40:00', '12:00:00', 19, 'SELF', 'Bus delay'),
(19, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'PRESENT', '08:00:00', '12:00:00', 19, 'SELF', NULL),
(19, CURDATE(), 'PRESENT', '08:00:00', NULL, 19, 'SELF', NULL);
