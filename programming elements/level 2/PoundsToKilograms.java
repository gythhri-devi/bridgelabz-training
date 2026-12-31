import java.util.Scanner;

public class PoundsToKilograms{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Enter pounds: ");
        double pounds = scanner.nextDouble();

        double kg = pounds*2.2;
        System.out.printf("The total kgs is %.2f for %.2f pounds",kg,pounds);

        scanner.close();
    }
}