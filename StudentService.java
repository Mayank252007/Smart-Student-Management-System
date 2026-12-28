package service;

import java.util.HashMap;
import java.util.Map;

import model.Student;

public class StudentService implements StudentOperations {

    // Store student records
    private Map<Integer, Student> students = new HashMap<>();

    // Add Student
    @Override
    public void addStudent(Student student) {

        int id = student.getStudentId();

        if (students.containsKey(id)) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.put(id, student);
        System.out.println("Student added successfully!");
    }

    // View All Students
    @Override
    public void viewAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        for (Student student : students.values()) {
            student.displayDetails();
            System.out.println("-------------------------");
        }
    }

    // Search Student
    @Override
    public void searchStudent(int studentId) {

        Student student = students.get(studentId);

        if (student != null) {
            student.displayDetails();
        } else {
            System.out.println("Student not found!");
        }
    }

    // Update Student
    @Override
    public void updateStudent(int studentId) {

        Student student = students.get(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("Student found!");
        System.out.println("Current Name: " + student.getName());

        System.out.println("Update functionality will be added next.");
    }

   
    @Override
    public void deleteStudent(int studentId) {

        if (students.containsKey(studentId)) {
            students.remove(studentId);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }
       
    // Get Student by ID
    public Student getStudent(int studentId) {

        return students.get(studentId);
    }

}
