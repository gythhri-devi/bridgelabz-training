import java.util.Scanner;

public class SumOfNaturalNumbersForLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer (n): ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a valid natural number.");
        } 
		else {
            // Compute sum using a for loop 
            long loopSum = 0;
            for (int i = 1; i <= n; i++) {
                loopSum += i;
            }

            // Compute sum using the formula 
            long formulaSum = (long) n * (n + 1) / 2;

            System.out.println("\nSum using for loop: " + loopSum);
            System.out.println("Sum using formula:  " + formulaSum);

            // Compare the results
            if (loopSum == formulaSum) {
                System.out.println("\nVerification: Both computations match and are correct!");
            } else {
                System.out.println("\nVerification: The computations do not match.");
            }
        }

        scanner.close();
    }
}
