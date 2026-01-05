import java.sql.*;

public class StudentAnalytics {
    private Connection conn;

    public StudentAnalytics(Database db) {
        this.conn = db.getConnection();
    }

    // Create tables if they don't exist
    public void createTables() {
        String studentsTable = "CREATE TABLE IF NOT EXISTS students (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "program TEXT NOT NULL);";

        String gradesTable = "CREATE TABLE IF NOT EXISTS grades (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "student_id INTEGER," +
                "course TEXT NOT NULL," +
                "grade REAL NOT NULL," +
                "FOREIGN KEY(student_id) REFERENCES students(id));";

        try {
            Statement stmt = conn.createStatement();
            stmt.execute(studentsTable);
            stmt.execute(gradesTable);
            stmt.close();

            System.out.println("Tables ready.");
        } catch (SQLException e) {
            System.out.println("Error creating tables: " + e.getMessage());
        }
    }

    // Add a new student
    public void addStudent(String name, String program) {
        String sql = "INSERT INTO students(name, program) VALUES(?, ?)";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, program);
            pstmt.executeUpdate();
            pstmt.close();

            System.out.println("Student added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }

    // Add a grade for a student
    public void addGrade(int studentId, String course, double grade) {
        String sql = "INSERT INTO grades(student_id, course, grade) VALUES(?, ?, ?)";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            pstmt.setString(2, course);
            pstmt.setDouble(3, grade);
            pstmt.executeUpdate();
            pstmt.close();

            System.out.println("Grade added successfully.");
        } catch (SQLException e) {
            System.out.println("Error adding grade: " + e.getMessage());
        }
    }

    // Calculate GPA for a student
    public void calculateGPA(int studentId) {
        String sql = "SELECT AVG(grade) AS gpa FROM grades WHERE student_id = ?";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                double gpa = rs.getDouble("gpa");
                System.out.println("GPA for student " + studentId + ": " + gpa);
            } else {
                System.out.println("No grades found.");
            }

            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.out.println("Error calculating GPA: " + e.getMessage());
        }
    }

    // View all students
    public void viewAllStudents() {
        String sql = "SELECT * FROM students";

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n--- All Students ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                        " | Name: " + rs.getString("name") +
                        " | Program: " + rs.getString("program"));
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error retrieving students: " + e.getMessage());
        }
    }

    // View all grades for a student
    public void viewGrades(int studentId) {
        String sql = "SELECT course, grade FROM grades WHERE student_id = ?";

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();

            System.out.println("\n--- Grades for Student " + studentId + " ---");
            while (rs.next()) {
                System.out.println(rs.getString("course") + ": " + rs.getDouble("grade"));
            }

            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.out.println("Error retrieving grades: " + e.getMessage());
        }
    }

    // Delete a student and their grades
    public void deleteStudent(int studentId) {
        String deleteGrades = "DELETE FROM grades WHERE student_id = ?";
        String deleteStudent = "DELETE FROM students WHERE id = ?";

        try {
            PreparedStatement pstmt1 = conn.prepareStatement(deleteGrades);
            pstmt1.setInt(1, studentId);
            pstmt1.executeUpdate();
            pstmt1.close();

            PreparedStatement pstmt2 = conn.prepareStatement(deleteStudent);
            pstmt2.setInt(1, studentId);
            pstmt2.executeUpdate();
            pstmt2.close();

            System.out.println("Student and related grades deleted.");
        } catch (SQLException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
}