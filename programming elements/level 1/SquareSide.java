import java.util.Scanner;

public class SquareSide{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the perimeter of the square: ");
        double perimeter = scanner.nextDouble();

        double side = perimeter / 4.0;
        System.out.println("The length of each side is: " + side);

        scanner.close();
    }
}