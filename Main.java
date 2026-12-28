import java.util.Scanner;

import model.Student;
import service.StudentService;
import utility.GradeCalculator;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentService service = new StudentService();

    public static void main(String[] args) {

        int choice;

        do {
            // System.out.println("\n====================================");
            System.out.println("   SMART STUDENT MANAGEMENT SYSTEM");
            System.out.println();
            //System.out.println("====================================");

            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Calculate Student Grade");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = readInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    service.viewAllStudents();
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int searchId = readInt();
                    service.searchStudent(searchId);
                    break;

                case 4:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = readInt();
                    service.updateStudent(updateId);
                    break;

                case 5:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = readInt();
                    service.deleteStudent(deleteId);
                    break;

                case 6:
                    calculateGrade();
                    break;

                case 7:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }

    //Add Student
    public static void addStudent() {

    System.out.print("Enter Student ID: ");
    int id = readInt();

    System.out.print("Enter Student Name: ");
    String name = sc.nextLine();

    int age = readAge();

    System.out.print("Enter Course: ");
    String course = sc.nextLine();

    double java = readMarks("Java");
    double dsa = readMarks("DSA");
    double database = readMarks("Database");
    double html = readMarks("HTML");
    double css = readMarks("CSS");

    Student student = new Student(
        id, name, age, course,
        java, dsa, database, html, css
    );

    service.addStudent(student);
}


    // Calculate Grade
    public static void calculateGrade() {

        System.out.print("Enter Student ID: ");
        int id = readInt();

        Student student = service.getStudent(id);

        if (student != null) {

            double total = GradeCalculator.calculateTotal(student);

            double percentage =
                GradeCalculator.calculatePercentage(student);

            String grade = GradeCalculator.calculateGrade(student);

            System.out.println("\n------ STUDENT RESULT ------");
            System.out.println("Name: " + student.getName());
            System.out.println("Total Marks: " + total + "/500");
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);

        } else {
            System.out.println("Student not found!");
        }
    }

    // Read integer safely
    public static int readInt() {

        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    // Read decimal number safely
    public static double readDouble() {

        while (true) {
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter valid marks: ");
            }
        }
    }
    
    // For valid Marks
    public static double readMarks(String subject) {

      while (true) {
        try {
            System.out.print("Enter " + subject + " Marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            if (marks < 0 || marks > 100) {
                throw new IllegalArgumentException(
                    "Marks must be between 0 and 100!"
                );
            }

            return marks;

        } catch (NumberFormatException e) {
            System.out.println("Please enter numeric marks!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
      }
    }

    //For Valid Age 
    public static int readAge() {

    while (true) {
        try {
            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            if (age <= 0) {
                throw new IllegalArgumentException(
                    "Age must be greater than zero!"
                );
            }

            return age;

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid age!");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
}