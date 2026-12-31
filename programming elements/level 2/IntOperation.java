import java.util.Scanner;

public class IntOperation{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = scanner.nextInt();

        System.out.print("Enter second number: ");
        int b = scanner.nextInt();
		
		System.out.print("Enter third number: ");
        int c = scanner.nextInt();

        double op1 = a+b*c;
		double op2 = a*b+c;
		double op3 = c+a/b;
		double op4 = a%b+c;
		
        System.out.printf("Result of int operations are %.2f, %.2f, %.2f, %.2f", op1, op2, op3, op4);

        scanner.close();
    }
}