import java.util.Scanner;

public class FindFactors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } 
		else {
            System.out.print("Factors of " + number + " are: ");

            // Check every number from 1 up to the input number
            for (int i = 1; i <= number; i++) {
                if (number % i == 0) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }

        scanner.close();
    }
}
