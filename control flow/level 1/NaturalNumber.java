
import java.util.Scanner;

public class NaturalNumber{
	public static void main(String [] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter number:");
		int number = scanner.nextInt();
		int sum=0;
		
		//conditional statements to check if number is natural; if so, its sum
		if (number%1 == 0){
			sum = n*(n+1)/2;
			System.out.println("Sum is"+sum);
		}
		else {
			System.out.print("Number is not natural");
		}
		
		scanner.close();
	}
}