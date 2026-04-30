import java.io.*;
import java.util.List;
import java.util.ArrayList;

/**
 * FileHandler for persistent data storage.
 */
public class FileHandler {
    private static final String DATA_FILE = "students.txt";
    private static final String BACKUP_FILE = "students_backup.txt";

    public static void saveStudents(List<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Student student : students) {
                writer.write(student.toFileString());
                writer.newLine();
            }
            System.out.println("[✓] Data saved to " + DATA_FILE);
        } catch (IOException e) {
            System.out.println("[✗] Save failed: " + e.getMessage());
        }
    }

    public static void createBackup() {
        try {
            java.nio.file.Files.copy(
                java.nio.file.Paths.get(DATA_FILE),
                java.nio.file.Paths.get(BACKUP_FILE),
                java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );
            System.out.println("[✓] Backup created: " + BACKUP_FILE);
        } catch (IOException e) {
            System.out.println("[✗] Backup failed: " + e.getMessage());
        }
    }

    public static List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("[✓] No data file. Starting fresh.");
            return students;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    Student student = Student.fromFileString(line);
                    students.add(student);
                } catch (Exception e) {
                    System.out.println("Skipping invalid line: " + line);
                }
            }
            System.out.println("[✓] " + students.size() + " students loaded.");
        } catch (IOException e) {
            System.out.println("[✗] Load failed: " + e.getMessage());
        }
        return students;
    }
}
