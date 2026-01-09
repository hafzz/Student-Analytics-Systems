A simple and interactive command‑line Student Analytics System built in Java. This tool allows users to add students, record grades, calculate GPA, and view academic summaries, all stored persistently using SQLite.
It was created to practice Java fundamentals, JDBC database connectivity, SQL queries, and user‑friendly CLI design

**Feautures**
- Add new students
- Add grades for each student
- View all students in the system
- View all grades for a specific student
- Automatic calculation of:
- Average grade (GPA)
- Course‑by‑course grade listing
- Delete a student and all related grades
- Clean and simple command‑line interface
- Persistent data storage using SQLite

**Tech Stack**
- Java (Object‑Oriented Programming)
- SQLite database
- JDBC (Java Database Connectivity)
- Command‑line interface (CLI)

  **Example Output**
  ===== Student Analytics System =====

1. Add Student
2. Add Grade
3. Calculate GPA
4. View All Students
5. View Grades
6. Delete Student
7. Exit
====================================

Choose an option (1-7): 3

Enter student ID: 1
GPA for student 1: 3.75

**Project Structure**
/student-analytics-system
│
├── lib
│   └── sqlite-jdbc.jar        # SQLite driver
│
└── src
    ├── Main.java              # Main menu + program entry point
    ├── Database.java          # Handles SQLite connection
    └── StudentAnalytics.java  # Core logic (CRUD + GPA)

**Sample GPA Calculator**
===== GPA Calculation =====

Grades:
Math: 85.0
Business: 92.0
Statistics: 78.0

GPA: 3.75

**What I Learned**
- Structuring a Java project using multiple classes
- Connecting Java applications to SQLite using JDBC
- Writing SQL queries for table creation and CRUD operations
- Designing a clean and interactive CLI menu
- Handling user input and validating data
- Implementing real‑world logic like GPA calculation



