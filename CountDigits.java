import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        int count = 0;

        if (number == 0) {
            count = 1;
        } else {
            // Iterate until number is not equal to 0
            while (number != 0) {
                // Remove the last digit from number
                number = number / 10;
      
                count++;
            }
        }

        System.out.println("Number of digits: " + count);
        
        scanner.close();
    }
}
