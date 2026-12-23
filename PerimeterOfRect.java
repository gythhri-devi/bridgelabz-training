import java.util.Scanner;

public class PerimeterOfRect{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = scanner.nextDouble();
		
		System.out.print("Enter width: ");
        double width = scanner.nextDouble();

        double perimeter = 2*(length*width);

        System.out.printf("%.2f is the perimeter", perimeter);

        scanner.close();
    }
}