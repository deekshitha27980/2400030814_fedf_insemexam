# Hibernate HQL Project - FSAD Exam

## Project Details
- **Package**: com.klef.fsad.exam
- **Database**: fsadexam
- **Technologies**: Maven, Hibernate 5.6.15, MySQL 8.0.33

## Entity Class
- **Ticket.java**: Entity with ID, Name, Date, Status, Priority

## Operations Implemented
1. **Insert Records**: Using persistent objects (session.save())
2. **Update Records**: Using HQL with positional parameters (?1, ?2, ?3)

## How to Run
1. Ensure MySQL is running (username: root, password: root)
2. Update hibernate.cfg.xml if needed with your MySQL credentials
3. Run ClientDemo.java main method

## Database Configuration
- Database name: fsadexam (auto-created)
- Connection: jdbc:mysql://localhost:3306/fsadexam

## HQL Operations
- INSERT: Using persistent objects
- UPDATE: HQL with positional parameters to update Name and Status by ID
