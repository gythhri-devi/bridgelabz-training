import java.util.Scanner;

public class TravelComputation {
   
   public static void main(String[] args) {
	  Scanner scanner = new Scanner(System.in);
	  
	  System.out.print("Enter name:");
      String name = scanner.nextLine();
      
	  System.out.print("Enter city you are travelling from:");
      String fromCity = scanner.nextLine();
      
	  System.out.print("Enter city you are travelling to:");
      String toCity = scanner.nextLine();
	  
	  System.out.print("Enter city you are travelling via:");
      String viaCity = scanner.nextLine();
      
	  System.out.print("Enter the distance from the starting city to the via city:");
      double distanceFromToVia = scanner.nextDouble();
	  
	  System.out.print("Enter the distance from the via city to the ending city:");
      double distanceViaToFinalCity = scanner.nextDouble();

	  System.out.print("Enter the time from the starting city to the via city:");
      double timeFromToVia = scanner.nextDouble();
	  
	  System.out.print("Enter the time from the via city to the ending city:");
      double timeViaToFinalCity = scanner.nextDouble();
	  
      double totalDistance = distanceFromToVia + distanceViaToFinalCity;
      int totalTime = timeFromToVia + timeViaToFinalCity;

      System.out.println("The Total Distance travelled by " + name + " from " + 
                         fromCity + " to " + toCity + " via " + viaCity +
                         " is " + totalDistance + " km and " +
                         "the Total Time taken is " + totalTime + " minutes");
   }
}
