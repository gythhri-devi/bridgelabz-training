import java.util.Scanner;

public class FindFactorsWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
		
		int i = 1;

        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } 
		else {
            System.out.print("Factors of " + number + " are: ");

            // Check every number from 1 up to the input number
            while (i <= number) {
				if (number % i == 0) {
					System.out.print(i + " ");
				}
				i++;
			}
           
        }

        scanner.close();
    }
}
