-- Insert Mock Schools
-- Sri Lankan Daham Pasalas (Sunday Schools)

USE teacher_attendance;

INSERT INTO schools (name, address, contact_email, contact_phone, is_active) VALUES
('Colombo International Daham Pasala', 'No. 45, Galle Road, Colombo 03', 'info@colombodp.lk', '+94112345678', TRUE),
('Kandy Central Daham Pasala', 'Temple Road, Kandy', 'principal@kandydp.lk', '+94812234567', TRUE),
('Galle Buddhist Academy', 'Fort Area, Galle', 'contact@galleacademy.lk', '+94912345678', TRUE),
('Jaffna Dhamma School', 'Main Street, Jaffna', 'admin@jaffnadp.lk', '+94212345678', TRUE);
