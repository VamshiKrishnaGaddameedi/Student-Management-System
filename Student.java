import java.util.Objects;

/**
 * Enhanced Student class for professional Student Management System.
 * Full fields with validation, auto-grade/performance calculation.
 * File persistence v2: id|name|age|gender|course|dept|marks|attendance
 * Backward compatible with v1 (pads missing fields with defaults).
 */
public class Student {
    private int studentId;
    private String name;
    private int age;
    private String gender;
    private String course;
    private String department;
    private double marks;
    private double attendance;

    // Constructor
    public Student(int studentId, String name, int age, String gender, String course, String department, double marks, double attendance) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.course = course;
        this.department = department;
        this.marks = marks;
        this.attendance = attendance;
    }

    // Getters/Setters with validation
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { 
        if (studentId > 0) this.studentId = studentId; 
        else throw new IllegalArgumentException("Student ID must be positive");
    }

    public String getName() { return name; }
    public void setName(String name) { 
        if (name != null && !name.trim().isEmpty()) this.name = name.trim(); 
        else throw new IllegalArgumentException("Name cannot be empty");
    }

    public int getAge() { return age; }
    public void setAge(int age) { 
        if (age >= 16 && age <= 100) this.age = age; 
        else throw new IllegalArgumentException("Age 16-100");
    }

    public String getGender() { return gender; }
    public void setGender(String gender) { 
        gender = gender.toUpperCase().trim();
        if (gender.equals("M") || gender.equals("F") || gender.equals("O")) this.gender = gender; 
        else throw new IllegalArgumentException("Gender: M/F/O");
    }

    public String getCourse() { return course; }
    public void setCourse(String course) { 
        if (course != null && !course.trim().isEmpty()) this.course = course.trim(); 
        else throw new IllegalArgumentException("Course cannot be empty");
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { 
        if (department != null && !department.trim().isEmpty()) this.department = department.trim(); 
        else throw new IllegalArgumentException("Department cannot be empty");
    }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { 
        if (marks >= 0 && marks <= 100) this.marks = marks; 
        else throw new IllegalArgumentException("Marks 0-100");
    }

    public double getAttendance() { return attendance; }
    public void setAttendance(double attendance) { 
        if (attendance >= 0 && attendance <= 100) this.attendance = attendance; 
        else throw new IllegalArgumentException("Attendance 0-100");
    }

    /**
     * Full grade scale.
     */
    public String calculateGrade() {
        if (marks >= 95) return "A+";
        if (marks >= 90) return "A";
        if (marks >= 75) return "B";
        if (marks >= 60) return "C";
        if (marks >= 40) return "D";
        return "F";
    }

    /**
     * Performance status using Utility or direct.
     */
    public String getPerformanceStatus() {
        return Utility.calculatePerformance(marks, attendance);
    }

    /**
     * Low attendance warning.
     */
    public boolean hasLowAttendance() {
        return attendance < 75;
    }

    /**
     * Pretty table string.
     */
    @Override
    public String toString() {
        return String.format("| %-5d | %-20s | %-3d | %-8s | %-12s | %-6s | %6.1f | %5.1f%% | %-8s | %-12s |", 
            studentId, name, age, gender, course, department, marks, attendance, 
            calculateGrade(), getPerformanceStatus());
    }

    /**
     * File format v2: id|name|age|gender|course|dept|marks|attendance
     */
    public String toFileString() {
        return studentId + "|" + name + "|" + age + "|" + gender + "|" + course + "|" + department + "|" + marks + "|" + attendance;
    }

    /**
     * Parse from file - v1 compat (pad with defaults).
     */
    public static Student fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 5) throw new IllegalArgumentException("Invalid format - too few fields");

        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        int age = Integer.parseInt(parts[2].trim());
        String course = parts[3].trim();
        double marks = Double.parseDouble(parts[4].trim());

        // v1 compat
        String gender = parts.length > 5 ? parts[5].trim() : "O";
        String dept = parts.length > 6 ? parts[6].trim() : "General";
        double att = parts.length > 7 ? Double.parseDouble(parts[7].trim()) : 80.0;

        return new Student(id, name, age, gender, course, dept, marks, att);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return studentId == student.studentId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
