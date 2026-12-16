# Hibernate-orm

# Student Management System (Java & Hibernate)

A menu-driven console application built in Java that performs batch insert and fetch operations on student records using Hibernate ORM and Oracle Database.

## Features
- **Batch Insertion:** Add multiple student records (Name and Degree/Qualification) in a single transaction.
- **Data Retrieval:** Fetch student details from the database using primary key lookups.
- **Singleton SessionFactory:** Efficiently manages database connections via a centralized `ConnectionProvider`.
- **JPA Annotations:** Uses Jakarta Persistence annotations (`@Entity`, `@Table`, `@Id`, `@GeneratedValue`) and Lombok (`@Data`) to reduce boilerplate code.

## Tech Stack
- **Language:** Java
- **ORM Framework:** Hibernate (Jakarta Persistence)
- **Database:** Oracle Database (XE)
- **Utilities:** Project Lombok
- **IDE:** Eclipse

## Project Structure
- `com.entity.Student` – Entity class mapped to the `student_Detail` database table with sequence-based ID generation.
- `com.connection.ConnectionProvider` – Singleton class responsible for configuring and providing the Hibernate `SessionFactory`.
- `OperationDao` – Data Access Object handling Hibernate sessions, transactions, `persist()`, and `get()` operations.
- `App` – Main entry point providing an interactive console menu (`Scanner`) for user operations.
- `resource/hibernate-cnf.xml` – Hibernate configuration file containing database connection properties and dialect settings.

## How to Run
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Utkarsh-FSD/student-management-system-hibernate.git](https://github.com/Utkarsh-FSD/student-management-system-hibernate.git)
