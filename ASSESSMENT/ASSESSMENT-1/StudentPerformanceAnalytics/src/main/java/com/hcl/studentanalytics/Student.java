
package com.hcl.studentanalytics;

public class Student {

    // Private final fields for immutability
    private final int studentId;
    private final String studentName;
    private final String department;
    private final int semester;

    private final double javaMarks;
    private final double sqlMarks;
    private final double pythonMarks;

    // Constructor
    public Student(int studentId, String studentName,
                   String department, int semester,
                   double javaMarks, double sqlMarks,
                   double pythonMarks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.semester = semester;
        this.javaMarks = javaMarks;
        this.sqlMarks = sqlMarks;
        this.pythonMarks = pythonMarks;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getSemester() {
        return semester;
    }

    public double getJavaMarks() {
        return javaMarks;
    }

    public double getSqlMarks() {
        return sqlMarks;
    }

    public double getPythonMarks() {
        return pythonMarks;
    }

    // Calculate total marks
    public double getTotalMarks() {
        return javaMarks + sqlMarks + pythonMarks;
    }

    // Calculate average marks
    public double getAverage() {
        return getTotalMarks() / 3.0;
    }

    // Calculate percentage
    public double getPercentage() {
        return (getTotalMarks() / 300.0) * 100;
    }

    // Performance classification
    public String getPerformance() {

        double percentage = getPercentage();

        if (percentage >= 90) {
            return "Excellent";
        } else if (percentage >= 75) {
            return "Good";
        } else if (percentage >= 60) {
            return "Average";
        } else {
            return "Needs Improvement";
        }
    }

    // Display student details
    @Override
    public String toString() {

        return "ID: " + studentId
                + " | Name: " + studentName
                + " | Department: " + department
                + " | Semester: " + semester
                + " | Total: " + getTotalMarks()
                + " | Average: " + String.format("%.2f", getAverage())
                + " | Percentage: " + String.format("%.2f", getPercentage()) + "%"
                + " | Performance: " + getPerformance();
    }
}
