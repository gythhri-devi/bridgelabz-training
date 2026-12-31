import java.util.Scanner;

public class CheckNumber{
	public static void main(String [] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter number:");
		int number = scanner.nextInt();
		
		//conditional statements to check if positive, negative or zero
		if (number == 0){
			System.out.print("The number is 0");
		}
		else if (number > 0){
			System.out.print("The number is positive");
		}
		else{
			System.out.print("The number is negative");
		}
		
		scanner.close();
	}
}