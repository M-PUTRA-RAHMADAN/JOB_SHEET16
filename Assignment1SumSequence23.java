import java.util.Scanner;

public class Assignment1SumSequence23 {
    private static final int ATTENDANCE_NUMBER = 23;
    private static final int MAX_N = 1000;

    private static long sumFirstNOddRecursive(int n) {
        if (n == 0) {
            return 0L;
        }
        return (2L * n - 1) + sumFirstNOddRecursive(n - 1);
    }

    private static long sumFirstNEvenRecursive(int n) {
        if (n == 0) {
            return 0L;
        }
        return (2L * n) + sumFirstNEvenRecursive(n - 1);
    }

    private static long sumFirstNOddIterative(int n) {
        long total = 0L;
        for (int i = 1; i <= n; i++) {
            total += 2L * i - 1;
        }
        return total;
    }

    private static long sumFirstNEvenIterative(int n) {
        long total = 0L;
        for (int i = 1; i <= n; i++) {
            total += 2L * i;
        }
        return total;
    }

    private static int readN(Scanner input) {
        while (true) {
            System.out.print("Enter N (0-" + MAX_N + "): ");
            if (input.hasNextInt()) {
                int n = input.nextInt();
                if (n >= 0 && n <= MAX_N) {
                    return n;
                }
                System.out.println("N must be between 0 and " + MAX_N + ".");
            } else {
                System.out.println("Please enter a whole number.");
                input.next();
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = readN(input);
        boolean oddAttendance = ATTENDANCE_NUMBER % 2 != 0;
        System.out.println("Attendance number: " + ATTENDANCE_NUMBER
                + " (" + (oddAttendance ? "odd" : "even") + ")");
        System.out.println("N = " + n);

        long oddRecursive = sumFirstNOddRecursive(n);
        long oddIterative = sumFirstNOddIterative(n);
        long evenRecursive = sumFirstNEvenRecursive(n);
        long evenIterative = sumFirstNEvenIterative(n);

        System.out.println("Odd attendance number sequence (first " + n + " odd numbers):");
        System.out.println("Recursive total: " + oddRecursive);
        System.out.println("Iterative total: " + oddIterative);
        System.out.println("Results match: " + (oddRecursive == oddIterative));
        System.out.println("Even attendance number sequence (first " + n + " even numbers):");
        System.out.println("Recursive total: " + evenRecursive);
        System.out.println("Iterative total: " + evenIterative);
        System.out.println("Results match: " + (evenRecursive == evenIterative));
        System.out.println("Applicable sequence for attendance number " + ATTENDANCE_NUMBER + ": "
                + (oddAttendance ? oddRecursive : evenRecursive));
    }
}
