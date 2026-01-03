import java.util.Scanner;

public class StudentPerformanceAnalytics {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1) Initialize variables
        int n;
        int i = 0;
        int total = 0;
        int count = 0;        // counts valid marks only
        int invalidCount = 0; // counts invalid marks

        // 2) Input number of students (or marks)
        System.out.print("Enter number of marks to input: ");
        n = sc.nextInt();

        // 3) Loop through marks
        while (i < n && i < 100) {
            System.out.print("Enter mark " + (i + 1) + " (0-100): ");
            int mark = sc.nextInt();

            // 4) If-Else: validate mark
            if (mark >= 0 && mark <= 100) {
                total += mark;
                count++;
            } else {
                invalidCount++;
                System.out.println("Invalid mark! Skipped.");
            }

            i++;
        }

        // 5) Handle case where no valid marks exist
        if (count == 0) {
            System.out.println("\nNo valid marks entered. Cannot calculate average.");
            System.out.println("Invalid marks count: " + invalidCount);
            sc.close();
            return;
        }

        // 6) Calculate average
        double average = (double) total / count;

        // 7) If-Else: classify performance trend
        String trend;
        if (average >= 70) {
            trend = "Strong Performance";
        } else {
            trend = "Needs Improvement";
        }

        // 8) Output results
        System.out.println("\n--- Summary ---");
        System.out.println("Valid marks count: " + count);
        System.out.println("Invalid marks count: " + invalidCount);
        System.out.printf("Average = %.2f%n", average);
        System.out.println("Trend = " + trend);

        sc.close();
    }
}
