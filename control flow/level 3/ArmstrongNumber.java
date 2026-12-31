import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
		
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        int sum = 0;
        int originalNumber = number;

        while (originalNumber != 0) {
            // Find each digit (remainder) and add its cube to sum
            int digit = originalNumber % 10;
            sum = sum + (digit * digit * digit);

            // Remove the last digit using integer division
            originalNumber = originalNumber / 10;
        }

        // Check if number and sum are the same and display the result
        if (number == sum) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }

        scanner.close();
    }
}
