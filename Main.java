import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Database db = new Database();
        db.connect();

        StudentAnalytics analytics = new StudentAnalytics(db);
        analytics.createTables();

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== Student Analytics System =====");
            System.out.println("1. Add new student");
            System.out.println("2. Add grade to student");
            System.out.println("3. Calculate GPA for student");
            System.out.println("4. View all students");
            System.out.println("5. View all grades for a student");
            System.out.println("6. Delete a student");
            System.out.println("7. Exit");
            System.out.println("====================================");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter program: ");
                    String program = scanner.nextLine();
                    analytics.addStudent(name, program);
                    break;

                case 2:
                    System.out.print("Enter student ID: ");
                    int studentId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter course name: ");
                    String course = scanner.nextLine();
                    System.out.print("Enter grade: ");
                    double grade = scanner.nextDouble();
                    analytics.addGrade(studentId, course, grade);
                    break;

                case 3:
                    System.out.print("Enter student ID: ");
                    int idForGpa = scanner.nextInt();
                    analytics.calculateGPA(idForGpa);
                    break;

                case 4:
                    analytics.viewAllStudents();
                    break;

                case 5:
                    System.out.print("Enter student ID: ");
                    int idForGrades = scanner.nextInt();
                    analytics.viewGrades(idForGrades);
                    break;

                case 6:
                    System.out.print("Enter student ID to delete: ");
                    int deleteId = scanner.nextInt();
                    analytics.deleteStudent(deleteId);
                    break;

                case 7:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);

        db.close();
        scanner.close();
    }
}