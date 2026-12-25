import java.util.Scanner;

public class PowerOfNumberWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the base number: ");
        int base = scanner.nextInt();

        System.out.print("Enter the exponent: ");
        int exponent = scanner.nextInt();

        long result = 1;
        int tempExponent = exponent;

        while (tempExponent > 0) {
            result *= base;
            tempExponent--;
        }

        System.out.println(base + "^" + exponent + " = " + result);
        scanner.close();
    }
}
