import java.util.Scanner;

public class Height{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter cms: ");
        double cms = scanner.nextDouble();

        double inches = cms/2.54;
		double feet = inches/12;
		
        System.out.printf("Your height in cm is %.2f, in inches %.2f, in feet is %.2f",cms,inches,feet);

        scanner.close();
    }
}