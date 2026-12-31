import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer (n): ");
        int n = scanner.nextInt();

        // Check if natural number
        if (n <= 0) {
            System.out.println("Please enter a valid natural number.");
            scanner.close();
            return;
        }

        // Compute sum using a while loop
        long loopSum = 0;
        int i = 1;
        while (i <= n) {
            loopSum += i;
            i++;
        }

        // Compute sum using the formula 
        long formulaSum = (long) n * (n + 1) / 2;

        System.out.println("Sum using while loop : " + loopSum);
        System.out.println("Sum using formula    : " + formulaSum);

        // Compare the results
        if (loopSum == formulaSum) {
            System.out.println("\nVerification: Both computations match and are correct!");
        } else {
            System.out.println("\nVerification: The computations do not match.");
        }

        scanner.close();
    }
}
