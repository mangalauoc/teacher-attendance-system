-- Insert Mock Users
-- Password for all users: "password123" (BCrypt hash below)
-- BCrypt hash of "password123": $2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha

USE teacher_attendance;

-- Admin User (no school affiliation)
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('admin@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'System Administrator', '+94771234567', 'ADMIN', NULL, NULL, TRUE, TRUE);

-- School 1: Colombo International Daham Pasala (school_id = 1)
-- Principal
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('principal.colombo@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Nimal Perera', '+94771234501', 'PRINCIPAL', 1, NULL, TRUE, TRUE);

-- Teachers-in-Charge
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('tic1.colombo@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Kamala Silva', '+94771234502', 'TEACHER_IN_CHARGE', 1, NULL, TRUE, TRUE),
('tic2.colombo@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Sunil Fernando', '+94771234503', 'TEACHER_IN_CHARGE', 1, NULL, TRUE, TRUE);

-- Teachers (assigned to TIC)
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('teacher1.colombo@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Saman Kumara', '+94771234504', 'TEACHER', 1, 3, TRUE, TRUE),
('teacher2.colombo@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Dilini Jayasinghe', '+94771234505', 'TEACHER', 1, 3, TRUE, TRUE),
('teacher3.colombo@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Ravi Mendis', '+94771234506', 'TEACHER', 1, 4, TRUE, TRUE),
('teacher4.colombo@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Nimali Bandara', '+94771234507', 'TEACHER', 1, 4, TRUE, TRUE),
('teacher5.colombo@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Prasad Wickramasinghe', '+94771234508', 'TEACHER', 1, 3, TRUE, TRUE);

-- School 2: Kandy Central Daham Pasala (school_id = 2)
-- Principal
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('principal.kandy@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Anura Dissanayake', '+94771234601', 'PRINCIPAL', 2, NULL, TRUE, TRUE);

-- Teachers-in-Charge
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('tic1.kandy@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Sandya Ratnayake', '+94771234602', 'TEACHER_IN_CHARGE', 2, NULL, TRUE, TRUE),
('tic2.kandy@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Chandana Wijesinghe', '+94771234603', 'TEACHER_IN_CHARGE', 2, NULL, TRUE, TRUE);

-- Teachers
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('teacher1.kandy@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Gayan Samaraweera', '+94771234604', 'TEACHER', 2, 10, TRUE, TRUE),
('teacher2.kandy@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Thilini Senanayake', '+94771234605', 'TEACHER', 2, 10, TRUE, TRUE),
('teacher3.kandy@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Kasun Rajapaksa', '+94771234606', 'TEACHER', 2, 11, TRUE, TRUE),
('teacher4.kandy@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Malini Gunasekara', '+94771234607', 'TEACHER', 2, 11, TRUE, TRUE);

-- School 3: Galle Buddhist Academy (school_id = 3)
-- Principal
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('principal.galle@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Roshan Jayasuriya', '+94771234701', 'PRINCIPAL', 3, NULL, TRUE, TRUE);

-- Teachers-in-Charge
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('tic1.galle@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Lakshmi Karunaratne', '+94771234702', 'TEACHER_IN_CHARGE', 3, NULL, TRUE, TRUE);

-- Teachers
INSERT INTO users (email, password, full_name, phone, role, school_id, teacher_in_charge_id, is_active, is_approved) VALUES
('teacher1.galle@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Chathura Perera', '+94771234703', 'TEACHER', 3, 17, TRUE, TRUE),
('teacher2.galle@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Nadeeka Silva', '+94771234704', 'TEACHER', 3, 17, TRUE, TRUE),
('teacher3.galle@daham.lk', '$2a$10$N9qo8uLOickgx2ZMRZoMye/1b1t8H8Qd0nCXjHk9n/hLqHrVJ76Ha', 'Buddhika Fernando', '+94771234705', 'TEACHER', 3, 17, TRUE, TRUE);
