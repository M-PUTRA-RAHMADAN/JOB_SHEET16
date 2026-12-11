import java.util.Locale;
import java.util.Scanner;

public class Assignment2TieredDiscount23 {
    private static final double DISCOUNT_RATE = 0.10;
    private static final int MAX_STAGES = 1000;

    private static double calculateFinalPrice(double currentPrice, int remainingStages, int stageNumber) {
        if (remainingStages == 0) {
            return currentPrice;
        }
        double discountedPrice = currentPrice * (1.0 - DISCOUNT_RATE);
        System.out.printf("Stage %d: Rp%.2f -> Rp%.2f (10%% off)%n",
                stageNumber, currentPrice, discountedPrice);
        return calculateFinalPrice(discountedPrice, remainingStages - 1, stageNumber + 1);
    }

    private static double readPrice(Scanner input) {
        while (true) {
            System.out.print("Initial item price (Rp): ");
            if (input.hasNextDouble()) {
                double price = input.nextDouble();
                if (Double.isFinite(price) && price >= 0.0) {
                    return price;
                }
                System.out.println("Enter a finite, non-negative price.");
            } else {
                System.out.println("Please enter a number.");
                input.next();
            }
        }
    }

    private static int readStages(Scanner input) {
        while (true) {
            System.out.print("Number of discount stages (0-" + MAX_STAGES + "): ");
            if (input.hasNextInt()) {
                int stages = input.nextInt();
                if (stages >= 0 && stages <= MAX_STAGES) {
                    return stages;
                }
                System.out.println("The number of stages must be between 0 and " + MAX_STAGES + ".");
            } else {
                System.out.println("Please enter a whole number.");
                input.next();
            }
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);
        double initialPrice = readPrice(input);
        int stages = readStages(input);
        double finalPrice = calculateFinalPrice(initialPrice, stages, 1);
        System.out.printf("Final price after %d stage(s): Rp%.2f%n", stages, finalPrice);
    }
}
