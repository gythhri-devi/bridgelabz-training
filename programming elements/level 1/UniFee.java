public class UniFee{
	public static void main(String[] args){
		int fee = 125000;
		int discountPercent = 10;
		
		double discount = fee*(10/100);
		double discountPrice = fee-discount;
		
		System.out.printf("The discount amount is %.2f and the discounted price is %.2f", discount, discountPrice);
	}
}