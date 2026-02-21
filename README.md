# cyber-crime-reporting-system
# Cyber Crime Reporting System Backend

Spring Boot REST backend for managing users and cyber crime complaints.

## Tech Stack
- Spring Boot
- Spring Data JPA
- Spring Security (password encryption)
- MySQL

## Features
1. User Registration
2. User Login
3. Add Complaint
4. View My Complaints
5. Admin View All Complaints
6. Update Complaint Status

## Run
1. Create MySQL database: `cybercrime_db`
2. Update credentials in `src/main/resources/application.properties`
3. Start application:
   ```bash
   mvn spring-boot:run
   ```

## API Endpoints
- `POST /api/auth/register`
- `POST /api/auth/login`
- `POST /api/complaints`
- `GET /api/complaints/my?userId={id}`
- `GET /api/complaints/admin/all`
- `PATCH /api/complaints/{complaintId}/status`