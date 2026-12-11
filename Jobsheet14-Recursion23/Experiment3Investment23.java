import java.util.Locale;
import java.util.Scanner;

public class Experiment3Investment23 {
    private static double calculateProfit(double balance, int years, double annualRatePercent) {
        if (years == 0) {
            return balance;
        }
        return (1.0 + annualRatePercent / 100.0)
                * calculateProfit(balance, years - 1, annualRatePercent);
    }

    private static double readNonNegativeDouble(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                if (Double.isFinite(value) && value >= 0.0) {
                    return value;
                }
                System.out.println("Enter a finite, non-negative amount.");
            } else {
                System.out.println("Please enter a number.");
                input.next();
            }
        }
    }

    private static int readNonNegativeInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (input.hasNextInt()) {
                int value = input.nextInt();
                if (value >= 0 && value <= 1000) {
                    return value;
                }
                System.out.println("Enter a number of years from 0 to 1000.");
            } else {
                System.out.println("Please enter a whole number.");
                input.next();
            }
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);
        double initialBalance = readNonNegativeDouble(input, "Initial balance amount (Rp): ");
        int years = readNonNegativeInt(input, "Investment duration (years): ");

        System.out.printf("Balance after %d years at 11%%: Rp%.2f%n",
                years, calculateProfit(initialBalance, years, 11.0));
        System.out.printf("Balance after %d years at 5%%:  Rp%.2f%n",
                years, calculateProfit(initialBalance, years, 5.0));
        System.out.printf("Balance after %d years at 10%%: Rp%.2f%n",
                years, calculateProfit(initialBalance, years, 10.0));
    }
}
