# Student Management System 🎓

A comprehensive RESTful API built with Spring Boot that manages users, courses, and student enrollments. This system features robust role-based access control (Admin, Teacher, Student) secured by JSON Web Tokens (JWT).

## 🚀 Tech Stack

- **Java 21**
- **Spring Boot 3**
- **Spring Security** (with JWT Authentication)
- **Spring Data JPA**
- **Lombok**
- **Maven**
- **Relational Database** (Configured via `application.properties`)

## ✨ Key Features

### Role-Based Access Control
The system relies on strict role-based authorization to secure endpoints:
- **ADMIN**: Has full system overview. Can add, delete, and demote teachers, and view all users in the system.
- **TEACHER**: Can manage courses (create, update, delete) and view all students enrolled in their specific courses.
- **STUDENT**: Can register, browse available courses, enroll in them, or withdraw from active enrollments.

### Security
- **Stateless Authentication**: Uses JWT (JSON Web Tokens) for authenticating API requests.
- **Password Hashing**: Uses `BCryptPasswordEncoder` to securely hash user passwords before storing them in the database.
- **IDOR Protection**: Security context checks ensure users can only modify or delete their own accounts and enrollments.

## 🏗️ Architecture

The application is built using a standard multi-tier architecture:
1. **Controllers**: Handle incoming HTTP requests and define REST endpoints.
2. **Services**: Contain business logic and security context validations.
3. **Repositories**: Interfaces extending `JpaRepository` for seamless database interactions.
4. **DTOs (Data Transfer Objects)**: Used to encapsulate request and response payloads, cleanly separating API models from internal database entities.

## 📡 API Endpoints

### Authentication & Users
- `POST /user/register` - Register a new student
- `POST /auth/login` - Authenticate user and receive JWT token
- `PUT /user/update` - Update account details (Authenticated)
- `DELETE /user/{id}` - Delete account (Authenticated)

### Admin (`/admin/**`) - *Requires ADMIN role*
- `POST /admin/addTeacher` - Promote/Add a new teacher
- `DELETE /admin/deleteUser/{id}` - Delete a teacher
- `GET /admin/findAll` - Retrieve all users
- `GET /admin/findByRole/{role}` - Retrieve users by specific role
- `PUT /admin/demoteTeacher/{id}` - Demote a teacher to student

### Teacher (`/teacher/**`) - *Requires TEACHER role*
- `POST /teacher/addCourse` - Create a new course
- `PUT /teacher/updateCourse` - Update course details
- `DELETE /teacher/deleteCourse/{id}` - Delete a course
- `GET /teacher/findCourseByCourseCode/{courseCode}` - Find course by code
- `GET /teacher/findCourseByName/{name}` - Find course by name
- `GET /teacher/AllStudentsEnrollToCourse/{courseCode}` - View all students enrolled in a course

### Student (`/student/**`) - *Requires STUDENT role*
- `POST /students/enrollCourse` - Enroll in a course
- `DELETE /removeCourse` - Drop a course (soft delete using `isEnrolled` flag)
- `GET /AllActiveCourses/{sid}` - View all active enrolled courses

*(Note: Ensure you pass the JWT token in the `Authorization: Bearer <token>` header for all protected routes.)*

## 🛠️ Setup & Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/shrikant1605/student-management-using-springboot.git
   cd student-management-system
   ```

2. **Configure Database**
   Update your `src/main/resources/application.properties` with your local database credentials (URL, username, password).

3. **Build the project**
   ```bash
   ./mvnw clean install
   ```

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

## 👨‍💻 Developer
This project was built from scratch as a practical implementation of Spring Boot, API design, and Spring Security fundamentals.

**Shrikant Mhaske**
- 📧 Email: [shrikantmhase05@gmail.com](mailto:shrikantmhase05@gmail.com)
- 🐙 GitHub: [@shrikant1605](https://github.com/shrikant1605)
