import java.util.Scanner;

public class QuotientReminder{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        double quotient = num1/num2;
		double reminder = num1%num2;
        System.out.println("The quotient is " + quotient);
		System.out.println("The reminder is " + reminder);

        scanner.close();
    }
}