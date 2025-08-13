# Spring Boot Student Management System (CLI)

A console-based Student Management System built with Spring Boot using a clean layered architecture.  
Supports CRUD operations and extra features like sorting, average calculation, and marks retrieval by subject.  
The system can switch between MySQL and Oracle databases simply by changing a property in `application.properties` — no source code changes needed.

## Features
- Add new student records
- View all students (sorted by marks descending)
- Fetch student marks by name
- Calculate average marks of all students
- Update student marks by name and subject
- Delete student records by name and subject
- Switch between MySQL and Oracle databases using a property file

---

## Architecture Overview

**Layers:**
1. CLI (Main Class) – Handles user interaction via `Scanner`
2. Controller Layer – `StudentController`, delegates to service
3. Service Layer – `StudentService`, business logic & messages
4. DAO Layer – MySQL and Oracle DAO implementations
5. DAO Factory – Selects DAO based on property file
6. Database – Executes SQL queries

---

## Information Flow

1. **User Interaction (CLI)**
   - User selects a menu option (1–7)
   - Main class calls the corresponding `StudentController` method

2. **Controller Layer**
   - Delegates to `IStudentService`
   - Passes user inputs without DB logic

3. **Service Layer**
   - Handles sorting, average calculation, and success/failure messages
   - Uses `IStudentDAO` for DB operations

4. **DAO Factory**
   - Reads `select.daoType` from `application.properties`
   - Returns `StudentMySQLDAO` or `StudentOracleDAO`

5. **DAO Layer**
   - Executes SQL queries using JDBC and `DataSource`
   - Returns results to service

6. **Database**
   - MySQL: uses `student.student_info` table
   - Oracle: uses `STUDENT` table with `STUD_SEQ.NEXTVAL`

---

## Key Feature – Change Database Without Code Change

application.properties:
```properties
select.daoType=mysql
        OR
select.daoType=oracle


