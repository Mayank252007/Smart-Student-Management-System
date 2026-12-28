package utility;

import model.Student;

public class GradeCalculator {

    // Calculate Total Marks
    public static double calculateTotal(Student student) {

        return student.getJavaMarks()
                + student.getDsaMarks()
                + student.getDatabaseMarks()
                + student.getHtmlMarks()
                + student.getCssMarks();
    }

    // Calculate Percentage
    public static double calculatePercentage(Student student) {

        double total = calculateTotal(student);

        return total / 5;
    }

    // Calculate Grade
    public static String calculateGrade(Student student) {

        double percentage = calculatePercentage(student);

        if (percentage >= 90) {
            return "A+";
        } 
        else if (percentage >= 80) {
            return "A";
        } 
        else if (percentage >= 70) {
            return "B";
        } 
        else if (percentage >= 60) {
            return "C";
        } 
        else if (percentage >= 40) {
            return "D";
        } 
        else {
            return "F";
        }
    }
}