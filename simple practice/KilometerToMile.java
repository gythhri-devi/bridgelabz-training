import java.util.Scanner;

public class KilometerToMile{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter kilometers: ");
        double km = scanner.nextDouble();

        double miles = km*0.621371;
        System.out.printf("%.2f is the miles", miles);

        scanner.close();
    }
}