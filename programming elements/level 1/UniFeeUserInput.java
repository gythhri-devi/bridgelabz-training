import java.util.Scanner;

public class UniFeeUserInput{
	public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.printf("Enter fee:");
		int fee = scanner.nextInt();
		
		System.out.printf("Enter discount percent:");
		int discountPercent = scanner.nextInt();
		
		double discount = fee*(discountPercent/100);
		double discountPrice = fee-discount;
		
		System.out.printf("The discount amount is %.2f and the discounted price is %.2f", discount, discountPrice);
	}
}