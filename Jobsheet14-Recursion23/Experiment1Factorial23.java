import java.util.Scanner;

public class Experiment1Factorial23 {
    private static int factorialRecursive(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorialRecursive(n - 1);
    }

    private static int factorialIterative(int n) {
        int result = 1;
        for (int i = n; i >= 1; i--) {
            result *= i;
        }
        return result;
    }

    private static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                return input.nextInt();
            }
            System.out.println("Please enter a whole number.");
            input.next();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        do {
            n = readInt(input, "Enter n (0-12): ");
            if (n < 0 || n > 12) {
                System.out.println("n must be between 0 and 12 so the int result does not overflow.");
            }
        } while (n < 0 || n > 12);

        int recursiveResult = factorialRecursive(n);
        int iterativeResult = factorialIterative(n);
        System.out.println("Recursive factorial: " + recursiveResult);
        System.out.println("Iterative factorial: " + iterativeResult);
        System.out.println("Results match: " + (recursiveResult == iterativeResult));
    }
}
