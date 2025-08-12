# Employee Leave Management System (Compact)

## Tech
- Java Servlets + JSP
- JDBC (MySQL)
- Bootstrap for basic UI

## Setup
1. Install MySQL and create DB: run `sql/elm_schema.sql`.
2. Update DB credentials in `src/com/elm/util/DBUtil.java`.
3. Import project into Eclipse/IntelliJ as Dynamic Web Project (or use Maven structure if you prefer).
4. Add MySQL Connector/J to project's `WEB-INF/lib`.
5. Build and deploy on Apache Tomcat (e.g., export WAR and put in `webapps`).
6. Open in browser: `http://localhost:8080/EmployeeLeaveCompact/` (login.jsp).

## Default credentials (demo)
- Admin: admin@example.com / admin123
- Employee: ravi@example.com / ravi123

## Notes (for CV & recruiter)
- Minimal demo to show JDBC, Servlets, JSP, role-based features.
- Improvements: password hashing (BCrypt), input validation, connection pooling, layered DAO, convert to Spring Boot.

## How to push
1. `git init`
2. `git add .` `git commit -m "Initial compact ELM"`
3. Create GitHub repo and push.
