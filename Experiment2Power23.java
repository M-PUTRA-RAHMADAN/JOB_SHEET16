import java.util.Scanner;

public class Experiment2Power23 {
    private static int calculatePower(int x, int y) {
        if (y == 0) {
            return 1;
        }
        return Math.multiplyExact(x, calculatePower(x, y - 1));
    }

    private static int calculatePowerIterative(int x, int y) {
        int result = 1;
        for (int i = 0; i < y; i++) {
            result = Math.multiplyExact(result, x);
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

    private static String buildSeries(int base, int exponent) {
        if (exponent == 0) {
            return "1";
        }
        StringBuilder series = new StringBuilder();
        for (int i = 0; i < exponent; i++) {
            if (i > 0) {
                series.append("x");
            }
            series.append(base);
        }
        return series.append("x1").toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int base = readInt(input, "Number to calculate: ");
        int exponent;
        do {
            exponent = readInt(input, "Exponent (0-12): ");
            if (exponent < 0 || exponent > 12) {
                System.out.println("The exponent must be between 0 and 12.");
            }
        } while (exponent < 0 || exponent > 12);

        try {
            int recursiveResult = calculatePower(base, exponent);
            int iterativeResult = calculatePowerIterative(base, exponent);
            System.out.println("Power series: " + buildSeries(base, exponent) + " = " + recursiveResult);
            System.out.println("Recursive result: " + recursiveResult);
            System.out.println("Iterative result: " + iterativeResult);
            System.out.println("Results match: " + (recursiveResult == iterativeResult));
        } catch (ArithmeticException exception) {
            System.out.println("The result is outside the range of a 32-bit int.");
        }
    }
}
