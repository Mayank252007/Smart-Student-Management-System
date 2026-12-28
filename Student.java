
package model;

public class Student extends Person {

    private int studentId;
    private String course;

    private double javaMarks;
    private double dsaMarks;
    private double databaseMarks;
    private double htmlMarks;
    private double cssMarks;

    // Constructor
    public Student(int studentId, String name, int age,
                   String course, double javaMarks,
                   double dsaMarks, double databaseMarks,
                   double htmlMarks, double cssMarks) {

        super(name, age);

        this.studentId = studentId;
        this.course = course;
        this.javaMarks = javaMarks;
        this.dsaMarks = dsaMarks;
        this.databaseMarks = databaseMarks;
        this.htmlMarks = htmlMarks;
        this.cssMarks = cssMarks;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getCourse() {
        return course;
    }

    public double getJavaMarks() {
        return javaMarks;
    }

    public double getDsaMarks() {
        return dsaMarks;
    }

    public double getDatabaseMarks() {
        return databaseMarks;
    }

    public double getHtmlMarks() {
        return htmlMarks;
    }

    public double getCssMarks() {
        return cssMarks;
    }

    // Overriding abstract method
    @Override
    public void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Course: " + course);

        System.out.println("Java Marks: " + javaMarks);
        System.out.println("DSA Marks: " + dsaMarks);
        System.out.println("Database Marks: " + databaseMarks);
        System.out.println("HTML Marks: " + htmlMarks);
        System.out.println("CSS Marks: " + cssMarks);
    }
}
