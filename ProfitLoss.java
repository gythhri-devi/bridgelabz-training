
public class ProfitLoss{
    public static void main(String[] args){
	
		int cost = 129;
		int selling = 191;
		
		int profit = selling-cost;
		double percent = (profit/cost)*100;

        System.out.printf("The cost price is %d and the selling price is %d. The profit is %d and the profit percentage is %.2f", cost, selling, profit, percent);

    }
}