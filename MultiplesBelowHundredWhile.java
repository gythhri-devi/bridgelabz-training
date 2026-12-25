import java.util.Scanner;

public class MultiplesBelowHundredWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = scanner.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
        } else {
            System.out.println("Multiples of " + number + " below 100:");
            
            int currentMultiple = number;
            
            // Start at the number itself and increment by the number each step
            while (currentMultiple < 100) {
                System.out.print(currentMultiple + " ");
                currentMultiple += number;
            }
        }

        scanner.close();
    }
}
