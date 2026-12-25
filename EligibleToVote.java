import java.util.Scanner;

public class EligibleToVote{
	public static void main(String [] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter age:");
		int age = scanner.nextInt();
		
		//conditional statements to check if eligible to vote
		if (age>=18){
			System.out.print("You are eligible to vote");
		}
		else {
			System.out.print("You are still a minor");
		}
		
		scanner.close();
	}
}