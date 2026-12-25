import java.util.Scanner;

public class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a positive integer greater than 1: ");
        int number = scanner.nextInt();
        
        if (number <= 1) {
            System.out.println("Please enter a number greater than 1.");
        } else {
            int candidate = number / 2;
            
            // Loop downward until a factor is found
            while (candidate >= 1) {
                if (number % candidate == 0) {
                    System.out.println("The greatest factor of " + number + " beside itself is: " + candidate);
                    break; 
                }
                candidate--;
            }
        }
        
        scanner.close();
    }
}
