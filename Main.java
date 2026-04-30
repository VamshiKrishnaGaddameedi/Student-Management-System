/**
 * Main - Traditional switch for Java8 compat.
 */
public class Main {
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "admin123";
    private static StudentManagementSystem sms;

    public static void main(String[] args) {
        Utility.showLoading("Initializing Student Management System", 100);
        sms = new StudentManagementSystem();

        if (!authenticateAdmin()) {
            Utility.printError("Login failed. Exiting.");
            return;
        }

        Utility.printHeader("WELCOME ADMIN - DASHBOARD");
        sms.viewAllStudents();

        int choice;
        do {
            showMainMenu();
            choice = Utility.getValidInt("Choice: ", 1, 17);
            handleMenuChoice(choice);
        } while (choice != 17);

        Utility.printCentered("Thank you!");
    }

    private static boolean authenticateAdmin() {
        Utility.printHeader("ADMIN LOGIN");
        System.out.println("Username: admin");
        System.out.println("Password: admin123 (Hint: 8 chars, starts with 'a')");
        Utility.printDivider();

        for (int attempt = 1; attempt <= 3; attempt++) {
            String user = Utility.getValidString("Username: ");
            String pass = Utility.getValidString("Password: ");

            if (ADMIN_USER.equals(user) && ADMIN_PASS.equals(pass)) {
                Utility.printSuccess("Login successful!");
                return true;
            }
            Utility.printError("Invalid credentials. Attempt " + attempt + "/3");
        }
        return false;
    }

    private static void showMainMenu() {
        Utility.printDivider();
        System.out.println("1.  Add Student");
        System.out.println("2.  View All Students");
        System.out.println("3.  Search by ID");
        System.out.println("4.  Search by Name");
        System.out.println("5.  Update Student");
        System.out.println("6.  Delete Student");
        System.out.println("7.  Show Topper");
        System.out.println("8.  Show Ranking (Marks)");
        System.out.println("9.  Average Marks & Stats");
        System.out.println("10. Filter by Course");
        System.out.println("11. Filter by Department");
        System.out.println("12. Sort by Name");
        System.out.println("13. Scholarship List");
        System.out.println("14. Backup Data");
        System.out.println("15. Grades Legend");
        System.out.println("16. Low Attendance Warnings");
        System.out.println("17. Exit");
        Utility.printDivider();
    }

    private static void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                sms.addStudent();
                break;
            case 2:
                sms.viewAllStudents();
                break;
            case 3:
                int id = Utility.getValidInt("ID: ", 1, Integer.MAX_VALUE);
                Student s = sms.searchStudentById(id);
                if (s != null) {
                    Utility.printStudentTableHeader();
                    System.out.println(s);
                } else {
                    Utility.printError("Not found!");
                }
                break;
            case 4:
                String name = Utility.getValidString("Name (partial): ");
                java.util.List<Student> results = sms.searchByName(name);
                if (results.isEmpty()) {
                    Utility.printWarning("No matches.");
                } else {
                    Utility.printHeader("SEARCH RESULTS");
                    Utility.printStudentTableHeader();
                    for (Student r : results) {
                        System.out.println(r);
                    }
                }
                break;
            case 5:
                sms.updateStudent();
                break;
            case 6:
                sms.deleteStudent();
                break;
            case 7:
                sms.showTopper();
                break;
            case 8:
                sms.showRankedByMarks();
                break;
            case 9:
                Utility.printHeader("STATS");
                sms.showStats();
                break;
            case 10:
                String course = Utility.getValidString("Course: ");
                sms.filterByCourse(course);
                break;
            case 11:
                String dept = Utility.getValidString("Department: ");
                sms.filterByDepartment(dept);
                break;
            case 12:
                sms.sortByName();
                sms.viewAllStudents();
                break;
            case 13:
                long eligible = sms.getStudents().stream().filter(student -> Utility.isScholarshipEligible(student.getMarks())).count();
                Utility.printHeader("SCHOLARSHIP ELIGIBLE");
                sms.getStudents().stream().filter(student -> Utility.isScholarshipEligible(student.getMarks())).forEach(System.out::println);
                System.out.println(eligible + " students eligible (marks >=90)");
                break;
            case 14:
                sms.backupData();
                break;
            case 15:
                Utility.printHeader("GRADES");
                System.out.println("A+ 95+, A 90-94, B 75-89, C 60-74, D 40-59, F <40");
                break;
            case 16:
                Utility.printHeader("LOW ATTENDANCE (<75%)");
                long low = sms.getStudents().stream().filter(Student::hasLowAttendance).count();
                if (low == 0) Utility.printSuccess("All good!");
                break;
            case 17:
                if (Utility.confirmAction("Exit?")) break;
                break;
            default:
                Utility.printError("Invalid choice!");
                break;
        }
        Utility.pause();
    }
}
