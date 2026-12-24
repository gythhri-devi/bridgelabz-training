import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the base of the triangle (in inches): ");
        double baseInches = scanner.nextDouble();

        System.out.print("Enter the height of the triangle (in inches): ");
        double heightInches = scanner.nextDouble();

        double areaSqInches = 0.5 * baseInches * heightInches;
        double areaSqCm = areaSqInches * 6.4516;

        System.out.printf("Area in square inches: %.2f sq in", areaSqInches);
        System.out.printf("Area in square centimeters: %.2f sq cm", areaSqCm);

        scanner.close();
    }
}