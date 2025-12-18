# Teacher Attendance System for Daham Pasala

A comprehensive attendance management system for Sri Lankan Sunday Schools (Daham Pasala) with multi-role access control, JWT authentication, and real-time notifications.

## 🎯 Features

### User Roles & Permissions
- **Teacher**: View own attendance, mark self-attendance
- **Teacher-in-Charge**: View assigned teachers' attendance
- **Principal**: View all teacher attendance in their school, mark attendance for teachers, approve registrations
- **Admin**: Full system access, manage all schools and users

### Core Functionality
- ✅ Self-service attendance marking
- ✅ Admin/Principal attendance marking for teachers
- ✅ Self-registration with approval workflow
- ✅ In-app notification system
- ✅ Configurable message templates (system-wide and school-specific)
- ✅ Role-based dashboards
- ✅ JWT authentication & authorization
- ✅ RESTful API with Spring Boot
- ✅ React frontend with modern UI

## 🛠️ Technology Stack

### Backend
- **Framework**: Spring Boot 4.0.0
- **Language**: Java 17
- **Database**: MySQL 8.0
- **Security**: Spring Security + JWT
- **ORM**: Spring Data JPA / Hibernate

### Frontend
- **Framework**: React 18
- **Routing**: React Router v6
- **HTTP Client**: Axios
- **Styling**: Custom CSS

### Infrastructure
- **Containerization**: Docker Compose
- **Build Tool**: Maven

## 📁 Project Structure

```
teachers-attendance-system/
├── docker/
│   └── init-scripts/          # Database initialization SQL files
├── src/main/
│   ├── java/com/mangala/attendance_system/
│   │   ├── config/            # Security & app configuration
│   │   ├── controller/        # REST API endpoints
│   │   ├── dto/               # Data Transfer Objects
│   │   ├── entity/            # JPA entities
│   │   ├── exception/         # Custom exceptions & handlers
│   │   ├── repository/        # Data access layer
│   │   ├── security/          # JWT & authentication
│   │   └── service/           # Business logic
│   └── resources/
│       └── application.properties
├── frontend/
│   ├── public/
│   └── src/
│       ├── components/        # React components
│       ├── context/           # Context providers
│       └── services/          # API services
├── docker-compose.yml
└── pom.xml
```

## 🚀 Getting Started

### Prerequisites
- Java 17
- Maven
- Docker & Docker Compose
- Node.js 16+ (for frontend)

### Step 1: Start MySQL Database

```bash
cd E:\SPRING\teachers-attendance-system
docker-compose up -d
```

This will:
- Start MySQL 8.0 container
- Create `teacher_attendance` database
- Initialize schema with 6 tables
- Load mock data (4 schools, 20+ users, attendance records)

### Step 2: Run Spring Boot Backend

```bash
mvn clean install
mvn spring-boot:run
```

Backend will start on: `http://localhost:8080`

### Step 3: Run React Frontend

```bash
cd frontend
npm install
npm start
```

Frontend will start on: `http://localhost:3000`

## 👤 Test Accounts

All test accounts use password: **`password123`**

| Email | Role | School |
|-------|------|--------|
| admin@daham.lk | ADMIN | - |
| principal.colombo@daham.lk | PRINCIPAL | Colombo International |
| tic1.colombo@daham.lk | TEACHER_IN_CHARGE | Colombo International |
| teacher1.colombo@daham.lk | TEACHER | Colombo International |
| principal.kandy@daham.lk | PRINCIPAL | Kandy Central |
| teacher1.kandy@daham.lk | TEACHER | Kandy Central |

## 📡 API Endpoints

### Authentication
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - Submit registration request
- `GET /api/auth/me` - Get current user

### Attendance
- `POST /api/attendance/mark` - Mark own attendance
- `POST /api/attendance/mark/{teacherId}` - Mark for teacher (Admin/Principal)
- `GET /api/attendance/my` - Get own attendance
- `GET /api/attendance/teacher/{id}` - Get teacher's attendance
- `GET /api/attendance/summary` - Get summary (role-based)

### Notifications
- `GET /api/notifications` - Get all notifications
- `GET /api/notifications/unread` - Get unread count
- `PUT /api/notifications/{id}/read` - Mark as read
- `DELETE /api/notifications/{id}` - Delete notification

### Admin
- `GET /api/admin/registrations/pending` - Get pending registrations
- `POST /api/admin/registrations/{id}/approve` - Approve registration
- `POST /api/admin/registrations/{id}/reject` - Reject registration

## 🗄️ Database Schema

### Core Tables
1. **schools** - School information
2. **users** - User accounts with roles
3. **user_registration_requests** - Self-registration workflow
4. **attendance_records** - Daily attendance tracking
5. **message_templates** - Configurable notification templates
6. **notifications** - In-app notifications

### Key Relationships
- User → School (many-to-one)
- Teacher → Teacher-in-Charge (self-referential)
- Attendance → User (marked for) + User (marked by)
- Message Template → School (nullable for system-wide)

## 🔐 Security Features

- JWT-based stateless authentication
- BCrypt password hashing
- Role-based access control (RBAC)
- Method-level security with @PreAuthorize
- CORS configuration for React frontend
- Token expiration (24 hours)
- Automatic token refresh handling

## 🎨 Frontend Features

### Pages & Components
- **Login/Register** - Authentication with form validation
- **Dashboard** - Role-based view with quick actions
- **Attendance Marking** - Self-service attendance form
- **Notifications** - Real-time notification center
- **Admin Panel** - Registration approval interface

### User Experience
- Clean, modern UI design
- Responsive layout
- Instant feedback for user actions
- Error handling with user-friendly messages
- Loading states and animations

## 📊 Business Logic

### Attendance Marking Rules
- Teachers can mark their own attendance (SELF marking type)
- Admins/Principals can mark attendance for teachers (ADMIN marking type)
- Cannot mark attendance for future dates
- One attendance record per user per day (unique constraint)
- Automatic notification sent for absent status

### Registration Workflow
1. User submits registration request
2. Request goes to PENDING status
3. Admin or school Principal reviews
4. If approved: User account created with temporary password
5. User receives in-app notification with credentials

### Message Template System
- System-wide templates (school_id = NULL)
- School-specific templates override system-wide
- Resolution: Check school-specific first, fallback to system
- Supports placeholders: {teacherName}, {date}

### Role-Based Access
- **ADMIN**: Access everything across all schools
- **PRINCIPAL**: Access school-wide data and users
- **TEACHER_IN_CHARGE**: Access assigned teachers only
- **TEACHER**: Access own data only

## 🧪 Testing

### Manual Testing Checklist
- [ ] Login with different roles
- [ ] Self-register and verify pending status
- [ ] Admin approves registration
- [ ] Teacher marks own attendance
- [ ] Principal marks attendance for teacher
- [ ] Verify absent notification created
- [ ] Check role-based dashboard access
- [ ] Verify attendance summary for each role
- [ ] Test notification marking as read
- [ ] Test attendance date validation

### API Testing with Postman/Curl

**Login:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"admin@daham.lk","password":"password123"}'
```

**Mark Attendance (with token):**
```bash
curl -X POST http://localhost:8080/api/attendance/mark \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "attendanceDate":"2024-01-15",
    "status":"PRESENT",
    "checkInTime":"08:00:00",
    "checkOutTime":"12:00:00"
  }'
```

## 🔄 Future Enhancements

- [ ] Email notifications (in addition to in-app)
- [ ] SMS notifications via Twilio
- [ ] Export attendance reports (PDF/Excel)
- [ ] Charts and analytics dashboard
- [ ] Mobile app (React Native/Flutter)
- [ ] WebSocket for real-time notifications
- [ ] Biometric attendance integration
- [ ] Leave management system
- [ ] Audit logs
- [ ] Multi-language support (Sinhala/Tamil/English)

## 🐛 Troubleshooting

### Backend Issues

**Port 8080 already in use:**
```bash
# Change port in application.properties
server.port=8081
```

**Database connection failed:**
```bash
# Check if MySQL container is running
docker ps

# Check MySQL logs
docker logs attendance_mysql
```

**JWT secret error:**
- Ensure jwt.secret in application.properties is at least 256 bits

### Frontend Issues

**CORS errors:**
- Verify backend CORS configuration includes `http://localhost:3000`
- Check SecurityConfig.java corsConfigurationSource()

**API calls failing:**
- Ensure backend is running on port 8080
- Check browser console for error details
- Verify token is stored in localStorage

## 📝 License

This project is for educational purposes for Sri Lankan Sunday Schools (Daham Pasala).

## 👥 Contributors

Built as a comprehensive full-stack application demonstrating:
- Spring Boot REST API development
- JWT authentication & authorization
- Role-based access control
- React frontend integration
- Docker containerization

---

**May the Triple Gem bless you!** 🙏

*Theruwan Saranai!*
