# JOBSHEET 16 — RECURSIVE FUNCTIONS

**Student Identity:**
* **Name:** Muhammad Putra Rahmadan
* **Student ID (NIM):** 264107020001
* **Class / Attendance No.:** TI-1I / 23

## Project Structure

```text
Jobsheet16-Recursion23/
├── README.md
├── Experiment1Factorial23.java       (recursive and iterative factorial)
├── Experiment2Power23.java           (recursive and iterative power)
├── Experiment3Investment23.java      (recursive compound investment balance)
├── Assignment1SumSequence23.java     (odd/even sums; attendance number 23)
├── Assignment2TieredDiscount23.java  (recursive 10% discount stages)
└── images/
    ├── experiment1-factorial.png
    ├── experiment2-power.png
    ├── experiment3-investment.png
    ├── assignment1-sums.png
    └── assignment2-discount.png
```

## 1. Objectives

This jobsheet practices recursive functions: a function solves a problem by calling itself on a smaller input until it reaches a base case. The experiments compare recursion with iteration, trace recursive calls, and apply recursion to factorials, powers, and investment growth. The assignments use recursion to calculate number sequences and a price after repeated discounts.

## 2. Experiment Results & Analysis

### 2.1 Experiment 1: Factorial with Recursion and Iteration

`Experiment1Factorial23.java` implements both `factorialRecursive(int n)` and `factorialIterative(int n)`. The recursive version uses `n == 0` as its stopping case and otherwise returns `n * factorialRecursive(n - 1)`. The iterative version multiplies the values from `n` down to 1. The program accepts `n` from 0 to 12 because the jobsheet specifies an `int` return type and `13!` exceeds the range of a Java `int`.

#### Code — `Experiment1Factorial23.java`

```java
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
```

#### Output

![Experiment 1 captured program output](images/experiment1-factorial.png)

The image is a rendered summary of actual program output, not a desktop screenshot.

#### Test Results

| Input `n` | Recursive result | Iterative result | Result |
|---:|---:|---:|:---:|
| 0 | 1 | 1 | Match |
| 1 | 1 | 1 | Match |
| 5 | 120 | 120 | Match |
| 12 | 479001600 | 479001600 | Match |

#### Experiment 1 Questions

**1. What is a recursive function? Identify the base case and recursive call in `factorialRecursive()`.**

A recursive function calls itself to solve a smaller version of the same problem. In `factorialRecursive()`, `if (n == 0) return 1;` is the **base case**: it stops further calls and supplies the known value `0! = 1`. The expression `n * factorialRecursive(n - 1)` is the **recursive call**: it reduces `n` toward zero, then multiplies the returned values while the calls unwind.

**2. Compare both functions for `n = 0`, `n = 1`, and `n = 5`.**

Both functions return 1, 1, and 120, respectively. The iterative function repeats multiplication in a loop and keeps its progress in local variables. The recursive function creates a call for each smaller `n`, keeps those calls on the call stack, and returns through them after reaching the base case. Their results match, but their execution flows differ.

**3. Trace the expansion and substitution phases for `factorialRecursive(4)`.**

Expansion (calls moving toward the base case):

```text
factorialRecursive(4)
= 4 * factorialRecursive(3)
= 4 * 3 * factorialRecursive(2)
= 4 * 3 * 2 * factorialRecursive(1)
= 4 * 3 * 2 * 1 * factorialRecursive(0)
```

Substitution (returns moving back through the calls):

```text
factorialRecursive(0) = 1
factorialRecursive(1) = 1 * 1 = 1
factorialRecursive(2) = 2 * 1 = 2
factorialRecursive(3) = 3 * 2 = 6
factorialRecursive(4) = 4 * 6 = 24
```

**4. What happens if the recursive call changes to `factorialRecursive(n + 1)`? Why, and how is it fixed?**

Starting at `n = 5`, the calls become 5, 6, 7, and so on, so they never reach the base case `n == 0`. Calls continue to consume stack space until Java throws `StackOverflowError`. This behavior was reproduced with the deliberately incorrect `n + 1` version under a small-stack test JVM. Restore `factorialRecursive(n - 1)` so each call moves toward zero.

### 2.2 Experiment 2: Power Function Using Recursion

`Experiment2Power23.java` implements `calculatePower(int x, int y)` and `calculatePowerIterative(int x, int y)`. For a non-negative exponent, the recursive function returns 1 when `y == 0`; otherwise it returns `x * calculatePower(x, y - 1)`. The sample output prints the multiplication series and compares the recursive and iterative results. `Math.multiplyExact()` reports an integer overflow instead of silently returning a wrapped value.

#### Code — `Experiment2Power23.java`

```java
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
```

#### Output

![Experiment 2 captured program output](images/experiment2-power.png)

#### Experiment 2 Questions

**1–2. When do recursive calls stop? Identify the base case and recursive call.**

Calls stop when `y == 0`, the base case that returns 1 (`x^0 = 1`). For any positive exponent, `x * calculatePower(x, y - 1)` is the recursive call. It reduces the exponent by one on each call until it reaches zero.

**3. Predict and verify `calculatePower(5, 0)` and `calculatePower(0, 5)`.**

`calculatePower(5, 0)` returns 1 because the exponent is zero. `calculatePower(0, 5)` returns 0 because it multiplies five zero factors. Both results were checked by running the program.

**4. Print the power series and compare with an iterative function.**

For base 2 and exponent 5, the program prints `2x2x2x2x2x1 = 32`. The recursive and iterative functions both return 32. Their results also match for the two cases above.

### 2.3 Experiment 3: Investment Balance Calculation Using Recursion

`Experiment3Investment23.java` calculates compound growth recursively. It accepts the starting balance and duration, then displays results at the original 11% rate and at 5% and 10% for the comparison requested in Question 4. The rate is passed as a percentage parameter to `calculateProfit(double balance, int years, double annualRatePercent)`.

#### Code — `Experiment3Investment23.java`

```java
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
```

```text
calculateProfit(balance, 0, rate) = balance
calculateProfit(balance, years, rate)
    = (1 + rate / 100) * calculateProfit(balance, years - 1, rate)
```

#### Output

![Experiment 3 captured program output](images/experiment3-investment.png)

#### Experiment 3 Questions

**1. Identify the base case and recursive call in `calculateProfit()`.**

The base case is `years == 0`, which returns the current balance because no more years of growth remain. The recursive call decreases the duration by one year; each level applies the annual growth factor `(1 + rate / 100)` to the value returned by the shorter-duration calculation.

**2. Trace `calculateProfit(100000, 3)` at the jobsheet's 11% rate.**

Expansion:

```text
1.11 * calculateProfit(100000, 2, 11)
1.11 * 1.11 * calculateProfit(100000, 1, 11)
1.11 * 1.11 * 1.11 * calculateProfit(100000, 0, 11)
```

Substitution:

```text
calculateProfit(100000, 0, 11) = 100000
calculateProfit(100000, 1, 11) = 1.11 * 100000 = 111000
calculateProfit(100000, 2, 11) = 1.11 * 111000 = 123210
calculateProfit(100000, 3, 11) = 1.11 * 123210 = 136763.10
```

**3. Predict `calculateProfit(100000, 0)` and `calculateProfit(100000, 1)`.**

At 0 years, the balance remains Rp100,000.00. At 1 year and 11%, it becomes Rp111,000.00. The program's 0-year case was run; the one-year value follows directly from the same function and rate.

**4. Make the percentage an additional parameter; compare 5% and 10% for 3 years.**

The annual rate is an explicit function parameter. For Rp100,000.00 over 3 years, 5% gives **Rp115,762.50** and 10% gives **Rp133,100.00**. The original 11% case gives **Rp136,763.10**. A higher annual rate produces a larger balance because growth is compounded each year.

### 2.4 Assignment 1: Recursive and Iterative Number Sums

`Assignment1SumSequence23.java` uses attendance number **23**, which is odd, so the applicable assignment result is the sum of the first `N` odd numbers. To show both rules in the jobsheet, the program also calculates the first `N` even numbers. Each sequence has a recursive and an iterative implementation, and the program compares the results. `N = 0` is allowed and returns zero; inputs are limited to 0–1000 to keep the recursive call depth bounded.

#### Code — `Assignment1SumSequence23.java`

```java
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
```

#### Output

![Assignment 1 captured program output](images/assignment1-sums.png)

#### Test Results (`N = 5`)

| Sequence | Terms | Recursive | Iterative | Applicable to attendance 23? |
|---|---|---:|---:|:---:|
| First five odd numbers | 1 + 3 + 5 + 7 + 9 | 25 | 25 | Yes |
| First five even numbers | 2 + 4 + 6 + 8 + 10 | 30 | 30 | No |

The odd sequence is selected for attendance number 23. Both functions agree for both sequences.

### 2.5 Assignment 2: Tiered 10% Discount

`Assignment2TieredDiscount23.java` applies a 10% discount recursively. Each stage uses the already discounted price, prints the before-and-after amounts, and calls the same function for the remaining stages. The final amount after `k` stages follows `initialPrice × 0.9^k`.

#### Code — `Assignment2TieredDiscount23.java`

```java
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
```

#### Output

![Assignment 2 captured program output](images/assignment2-discount.png)

#### Test Results

| Initial price | Stages | Stage prices | Final price |
|---:|---:|---|---:|
| Rp1,000.00 | 3 | Rp1,000.00 → Rp900.00 → Rp810.00 → Rp729.00 | Rp729.00 |
| Rp100.00 | 0 | No discount stage | Rp100.00 |

## 3. Build and Run

Use Java 8 or later. From this project directory, compile the sources and run any one program:

```bash
javac *.java
java Experiment1Factorial23
java Experiment2Power23
java Experiment3Investment23
java Assignment1SumSequence23
java Assignment2TieredDiscount23
```

Run one `java` command at a time and enter the values requested by that program. No external libraries are required. Generated output images are rendered summaries of successful program runs; they are not claimed to be screenshots of a terminal window.

## 4. Verification

All five Java classes compiled together with `javac -Xlint:all`. Fifteen input/output scenarios passed automated assertions, including factorial boundary values, invalid factorial input, the power base cases and multiplication overflow, investment rates, `N = 0` and `N = 5` sums, and zero- and three-stage discounts. The incorrect factorial mutation also produced `StackOverflowError` in a separate constrained-stack test; the delivered source contains the corrected `n - 1` call.
