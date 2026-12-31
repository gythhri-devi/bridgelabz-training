import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Store the original number to check divisibility later
        int originalNumber = number;
        
        int sum = 0;

        while (number > 0) {
            int digit = number % 10; // Extract the last digit
            sum += digit;            // Add each digit to sum
            number /= 10;            // Remove the last digit
        }

        // Check if the original number is perfectly divisible by the sum
        if (sum != 0 && originalNumber % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }

        scanner.close();
    }
}
