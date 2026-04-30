import java.util.Scanner;

public class Utility {
    private static final Scanner scanner = new Scanner(System.in);

    public static int getValidInt(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                scanner.nextLine();
                if (value >= min && value <= max) return value;
                System.out.println("Invalid range. Try between " + min + "-" + max);
            } else {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
            }
        }
    }

    public static double getValidDouble(String prompt, double min, double max) {
        double value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                scanner.nextLine();
                if (value >= min && value <= max) return value;
                System.out.println("Invalid range. Try between " + min + "-" + max);
            } else {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
            }
        }
    }

    public static String getValidString(String prompt) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Input cannot be empty.");
        }
    }

    public static String getValidGender() {
        while (true) {
            String gender = getValidString("Enter Gender (M/F/O): ").toUpperCase();
            if (gender.equals("M") || gender.equals("F") || gender.equals("O")) return gender;
            System.out.println("Enter M, F, or O only.");
        }
    }

    public static void showLoading(String message, int duration) {
        System.out.print(message + " [");
        for (int i = 0; i < 10; i++) {
            System.out.print("=");
            try { Thread.sleep(duration); } catch (InterruptedException e) { }
        }
        System.out.println("] Done!");
    }

    public static void printHeader(String title) {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("  *** " + title.toUpperCase() + " ***");
        System.out.println("═".repeat(60));
    }

    public static void printStudentTableHeader() {
        System.out.println("\n" + "+".repeat(140));
        System.out.printf("| %-5s | %-20s | %-3s | %-8s | %-12s | %-6s | %6s | %7s | %-8s | %-12s |%n", 
            "ID", "Name", "Age", "Gender", "Course", "Dept", "Marks", "Att %", "Grade", "Status" );
        System.out.println("+".repeat(140));
    }

    public static void printDivider() {
        System.out.println("─".repeat(60));
    }

    public static void printCentered(String text) {
        int padding = (60 - text.length()) / 2;
        System.out.println(" ".repeat(padding) + text);
    }

    public static void printSuccess(String msg) {
        System.out.println("[✓] " + msg);
    }

    public static void printWarning(String msg) {
        System.out.println("[!] " + msg);
    }

    public static void printError(String msg) {
        System.out.println("[✗] " + msg);
    }

    public static boolean confirmAction(String action) {
        System.out.print(action + " (y/n)? ");
        return scanner.nextLine().trim().toLowerCase().startsWith("y");
    }

    public static void pause() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }

    public static String calculatePerformance(double marks, double attendance) {
        boolean highMarks = marks >= 85;
        boolean goodAtt = attendance >= 85;
        if (highMarks && goodAtt) return "Excellent";
        if (highMarks || goodAtt) return "Good";
        if (marks >= 60 || attendance >= 70) return "Average";
        return "Poor";
    }

    public static boolean isScholarshipEligible(double marks) {
        return marks >= 90;
    }
}
