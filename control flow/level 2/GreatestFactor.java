import java.util.Scanner;

public class GreatestFactor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer greater than 1: ");
        int number = scanner.nextInt();

        if (number <= 1) {
            System.out.println("Please enter a number greater than 1.");
        } else {
            int greatestFactor = 1;

            // Start from number / 2 and count down to find the largest divisor first
            for (int i = number / 2; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break; // Stop once the first (largest) factor is found
                }
            }

            System.out.println("The greatest factor of " + number + " besides itself is: " + greatestFactor);
        }

        scanner.close();
    }
}
