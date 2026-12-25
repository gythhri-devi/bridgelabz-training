import java.util.Scanner;

public class DivideByFive{
	public static void main(String [] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter number:");
		int number = scanner.nextInt();
		
		//conditional statements to check if divisible by 5
		if (number%5==0){
			System.out.print("The number is divisible by 5");
		}
		else {
			System.out.print("The number isnt divisible by 5");
		}
		
		scanner.close();
	}
}