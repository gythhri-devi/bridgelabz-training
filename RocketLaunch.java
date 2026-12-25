import java.util.Scanner;

public class RocketLaunch{
	public static void main(String [] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter number:");
		int number = scanner.nextInt();
		
		//recursion till 1 using while loop
		while(number>1){
			System.out.println(number+"%n");
			number-=1;
		}
		
		scanner.close();
	}
}