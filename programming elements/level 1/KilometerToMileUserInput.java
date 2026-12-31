import java.util.Scanner;

public class KilometerToMileUserInput{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.printf("Enter kilometers: ");
        double km = scanner.nextDouble();

        double miles = km/1.6;
        System.out.printf("The total miles is %.2f for %.2f kms",miles,km);

        scanner.close();
    }
}