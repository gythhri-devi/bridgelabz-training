import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double sum = 0;
        double number=0.0;

        System.out.println("Enter numbers to add (enter 0 to stop):");

        // Keep reading numbers until 0 is entered
        while (true) {
            number = scanner.nextInt();
            
            if (number == 0) {
                break; // Exit the loop
            }
            
            sum += number; 
        }

        System.out.println("Total sum: " + sum);
        scanner.close();
    }
}
