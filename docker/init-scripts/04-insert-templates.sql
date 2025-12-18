-- Insert Mock Message Templates
-- System-wide and school-specific templates

USE teacher_attendance;

-- System-wide template for absent notifications (created by admin, user_id=1)
INSERT INTO message_templates (template_name, template_key, message_content, school_id, is_active, created_by) VALUES
('Default Absent Notification', 'ABSENT_NOTIFICATION',
'Dear {teacherName}, You were marked absent on {date}. Please contact the administration office if this is an error. May the Triple Gem bless you!',
NULL, TRUE, 1);

-- System-wide template for late arrivals
INSERT INTO message_templates (template_name, template_key, message_content, school_id, is_active, created_by) VALUES
('Default Late Notification', 'LATE_NOTIFICATION',
'Dear {teacherName}, You were marked late on {date} at {checkInTime}. Please try to arrive on time for future sessions.',
NULL, TRUE, 1);

-- School-specific template for Colombo (school_id=1, created by principal, user_id=2)
INSERT INTO message_templates (template_name, template_key, message_content, school_id, is_active, created_by) VALUES
('Colombo Absent Notification', 'ABSENT_NOTIFICATION',
'Venerable Teacher {teacherName}, We noticed your absence on {date} at Colombo International Daham Pasala. Your presence is valuable to our students. Please inform us if you need any support. Theruwan Saranai!',
1, TRUE, 2);

-- School-specific template for Kandy (school_id=2, created by principal, user_id=9)
INSERT INTO message_templates (template_name, template_key, message_content, school_id, is_active, created_by) VALUES
('Kandy Absent Notification', 'ABSENT_NOTIFICATION',
'පූජ්‍ය ගුරුතුමනි {teacherName}, ඔබ {date} දිනයේ නොපැමිණි බව අප දැනගත්තෙමු. කරුණාකර අප සමග සම්බන්ධ වන්න. බුදුසරණයි!',
2, TRUE, 9);

-- System-wide template for registration approval
INSERT INTO message_templates (template_name, template_key, message_content, school_id, is_active, created_by) VALUES
('Registration Approved', 'REGISTRATION_APPROVED',
'Welcome {teacherName}! Your registration request has been approved. Your temporary password is: {tempPassword}. Please change it after your first login. May you serve the Dhamma with joy!',
NULL, TRUE, 1);

-- System-wide template for registration rejection
INSERT INTO message_templates (template_name, template_key, message_content, school_id, is_active, created_by) VALUES
('Registration Rejected', 'REGISTRATION_REJECTED',
'Dear {teacherName}, We regret to inform you that your registration request has been declined. Reason: {reason}. Please contact the administration for more information.',
NULL, TRUE, 1);
