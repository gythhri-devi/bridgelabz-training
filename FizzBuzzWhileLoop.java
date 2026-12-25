import java.util.Scanner;

public class FizzBuzzWhileLoop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");

        // Check if the input is a valid integer
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();

            // Check if the integer is positive
            if (n > 0) {
                int i = 1;
                while (i <= n) {
                    if (i % 3 == 0 && i % 5 == 0) {
                        System.out.println("FizzBuzz");
                    } else if (i % 3 == 0) {
                        System.out.println("Fizz");
                    } else if (i % 5 == 0) {
                        System.out.println("Buzz");
                    } else {
                        System.out.println(i);
                    }
                    i++;
                }
            } else {
                System.out.println("Please enter a positive integer greater than 0.");
            }
        } else {
            System.out.println("Invalid input. Please enter a valid integer.");
        }

        scanner.close();
    }
}
