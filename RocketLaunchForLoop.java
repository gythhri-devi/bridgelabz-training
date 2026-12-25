import java.util.Scanner;

public class RocketLaunchForLoop{
	public static void main(String [] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter number:");
		int number = scanner.nextInt();
		
		//recursion till 1 using for loop
		for (int i=number; i>1; i--){
			System.out.println(number+"%n");
		}
		
		scanner.close();
	}
}