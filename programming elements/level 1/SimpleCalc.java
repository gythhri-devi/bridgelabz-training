import java.util.Scanner;

public class SimpleCalc{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        double sum = num1 + num2;
		double sub = num1 - num2;
		double mul = num1 * num2;
		double div = num1 / num2;
		
        System.out.printf("The sum, subraction, product, and division is %.2f, %.2f, %.2f, %.2f", sum, sub, mul, div);

        scanner.close();
    }
}