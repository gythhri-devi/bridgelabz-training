import java.util.Scanner;

public class SmallestOfThree{
	public static void main(String [] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter first number:");
		int num1 = scanner.nextInt();
		
		System.out.print("Enter second number:");
		int num2 = scanner.nextInt();
		
		System.out.print("Enter third number:");
		int num3 = scanner.nextInt();
		
		//conditional statements to check if first is the smallest
		if (num1<num2 && num1<num3){
			System.out.print("First number is smallest of three");
		}
		else {
			System.out.print("First number not the smallest");
		}
		
		scanner.close();
	}
}