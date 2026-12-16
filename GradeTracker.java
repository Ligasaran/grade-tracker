import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {
    static String gradeFor(double avg) {
        if (avg >= 75) return "A";
        if (avg >= 65) return "B";
        if (avg >= 55) return "C";
        if (avg >= 45) return "D";
        return "F";
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> subjects = new ArrayList<>();
        ArrayList<Double> marks = new ArrayList<>();
        System.out.println("Grade Tracker. Type 'done' as the subject name to finish.");
        while (true) {
            System.out.print("Subject: ");
            String name = in.nextLine().trim();
            if (name.equalsIgnoreCase("done")) break;
            System.out.print("Mark (0-100): ");
            try {
                double mark = Double.parseDouble(in.nextLine().trim());
                if (mark < 0 || mark > 100) {
                    System.out.println("Mark must be between 0 and 100.");
                    continue;
                }
                subjects.add(name);
                marks.add(mark);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
        if (marks.isEmpty()) {
            System.out.println("No subjects entered.");
            return;
        }
        double total = 0;
        for (int i = 0; i < marks.size(); i++) {
            total += marks.get(i);
            System.out.println(subjects.get(i) + ": " + marks.get(i));
        }
        double avg = total / marks.size();
        System.out.printf("Average: %.2f  Grade: %s%n", avg, gradeFor(avg));
    }
}
