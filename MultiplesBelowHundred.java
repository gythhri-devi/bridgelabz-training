import java.util.Scanner;

public class MultiplesBelowHundred {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = scanner.nextInt();

        if (num <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
        } else {
            System.out.println("Multiples of " + num + " below 100 are:");
            
            // Start at the number itself and increment by the number each step
            for (int i = num; i < 100; i += num) {
                System.out.print(i + " ");
            }
        }

        scanner.close();
    }
}
