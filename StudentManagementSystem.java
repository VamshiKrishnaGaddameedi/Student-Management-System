import java.util.*;

/**
 * Core business logic for Student Management System.
 * Advanced features: filters, stats, ranking, scholarship.
 * Modular: delegates to Utility/FileHandler/Student.
 */
public class StudentManagementSystem {
    private List<Student> students;
    private int nextId = 1;

    public StudentManagementSystem() {
        students = FileHandler.loadStudents();
        if (!students.isEmpty()) {
            nextId = students.stream().mapToInt(Student::getStudentId).max().orElse(0) + 1;
        }
    }

    // Core CRUD
    public void addStudent() {
        try {
            int id = nextId++;
            String name = Utility.getValidString("Enter Full Name: ");
            int age = Utility.getValidInt("Enter Age: ", 16, 100);
            String gender = Utility.getValidGender();
            String course = Utility.getValidString("Enter Course: ");
            String dept = Utility.getValidString("Enter Department: ");
            double marks = Utility.getValidDouble("Enter Marks (0-100): ", 0, 100);
            double att = Utility.getValidDouble("Enter Attendance % (0-100): ", 0, 100);

            Student student = new Student(id, name, age, gender, course, dept, marks, att);
            students.add(student);
            FileHandler.saveStudents(students);
            Utility.printSuccess("Student added with ID: " + id);
            if (student.hasLowAttendance()) {
                Utility.printWarning("Low attendance warning!");
            }
        } catch (IllegalArgumentException e) {
            Utility.printError(e.getMessage());
        }
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            Utility.printWarning("No students.");
            return;
        }
        Utility.printStudentTableHeader();
        for (Student s : students) {
            System.out.println(s);
        }
        System.out.println("+" + "─".repeat(138) + "+");
        showStats();
    }

    public Student searchStudentById(int id) {
        return students.stream().filter(s -> s.getStudentId() == id).findFirst().orElse(null);
    }

    public List<Student> searchByName(String name) {
        return students.stream().filter(s -> s.getName().toLowerCase().contains(name.toLowerCase())).toList();
    }

    public void updateStudent() {
        int id = Utility.getValidInt("Enter Student ID to update: ", 1, Integer.MAX_VALUE);
        Student student = searchStudentById(id);
        if (student == null) {
            Utility.printError("Student not found!");
            return;
        }
        Utility.printSuccess("Found: " + student.getName());

        // Selective update
        if (Utility.confirmAction("Update Name?")) {
            student.setName(Utility.getValidString("New Name: "));
        }
        if (Utility.confirmAction("Update Age?")) {
            student.setAge(Utility.getValidInt("New Age: ", 16, 100));
        }
        // ... similar for other fields
        if (Utility.confirmAction("Update Marks?")) {
            student.setMarks(Utility.getValidDouble("New Marks: ", 0, 100));
        }
        if (Utility.confirmAction("Update Attendance?")) {
            double newAtt = Utility.getValidDouble("New Attendance: ", 0, 100);
            student.setAttendance(newAtt);
            if (newAtt < 75) Utility.printWarning("Low attendance!");
        }

        FileHandler.saveStudents(students);
        Utility.printSuccess("Updated!");
    }

    public void deleteStudent() {
        int id = Utility.getValidInt("Enter Student ID to delete: ", 1, Integer.MAX_VALUE);
        Student student = searchStudentById(id);
        if (student == null) {
            Utility.printError("Not found!");
            return;
        }
        if (Utility.confirmAction("Delete " + student.getName() + "?")) {
            students.remove(student);
            FileHandler.saveStudents(students);
            Utility.printSuccess("Deleted!");
        }
    }

    // Advanced Features
    public void showTopper() {
        if (students.isEmpty()) return;
        Student topper = students.stream()
            .max(Comparator.comparingDouble(Student::getMarks))
            .orElse(null);
        Utility.printHeader("TOPPER");
        System.out.println(topper);
    }

    public double getAverageMarks() {
        if (students.isEmpty()) return 0;
        return students.stream().mapToDouble(Student::getMarks).average().orElse(0);
    }

    public void showStats() {
        long total = students.size();
        long pass = students.stream().filter(s -> s.getMarks() >= 40).count();
        long scholarship = students.stream().filter(s -> Utility.isScholarshipEligible(s.getMarks())).count();
        double avg = getAverageMarks();

        Utility.printDivider();
        System.out.printf("Total: %d | Pass: %d | Fail: %d | Avg Marks: %.1f | Scholarship Eligible: %d%n", 
            total, pass, total - pass, avg, scholarship);
        Utility.printDivider();
    }

    public void showRankedByMarks() {
        List<Student> sorted = new ArrayList<>(students);
        sorted.sort(Comparator.comparingDouble(Student::getMarks).reversed());
        Utility.printHeader("RANKING BY MARKS");
        Utility.printStudentTableHeader();
        for (int i = 0; i < sorted.size(); i++) {
            System.out.printf("Rank %d: %s%n", i+1, sorted.get(i));
        }
        System.out.println("+" + "─".repeat(138) + "+");
    }

    public void filterByCourse(String course) {
        List<Student> filtered = students.stream().filter(s -> s.getCourse().equalsIgnoreCase(course)).toList();
        if (filtered.isEmpty()) {
            Utility.printWarning("No students in " + course);
            return;
        }
        Utility.printHeader("COURSE: " + course);
        Utility.printStudentTableHeader();
        for (Student s : filtered) {
            System.out.println(s);
        }
        System.out.println("+" + "─".repeat(138) + "+");
    }

    public void filterByDepartment(String dept) {
        // Similar to course
        List<Student> filtered = students.stream().filter(s -> s.getDepartment().equalsIgnoreCase(dept)).toList();
        if (filtered.isEmpty()) {
            Utility.printWarning("No students in " + dept);
            return;
        }
        Utility.printHeader("DEPARTMENT: " + dept);
        Utility.printStudentTableHeader();
        for (Student s : filtered) {
            System.out.println(s);
        }
        System.out.println("+" + "─".repeat(138) + "+");
    }

    public void backupData() {
        FileHandler.createBackup();
    }

    // Getters
    public List<Student> getStudents() { return students; }
    public void sortByMarks() {
        students.sort(Comparator.comparingDouble(Student::getMarks).reversed());
    }
    public void sortByName() {
        students.sort(Comparator.comparing(Student::getName));
    }
}
