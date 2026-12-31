import java.util.Scanner;

public class SimpleInterest{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal: ");
        int principal = scanner.nextInt();
		
		System.out.print("Enter rate: ");
        int rate = scanner.nextInt();
		
		System.out.print("Enter time: ");
        int time = scanner.nextInt();
		
        int interest = (principal*rate*time)/100;

        System.out.printf("%d is the interest", interest);

        scanner.close();
    }
}