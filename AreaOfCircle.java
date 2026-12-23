import java.util.Scanner;

public class AreaOfCircle{
    public static void main(String[] args){
		int pi=3.14;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();

        double area = pi*(radius*radius);

        System.out.printf("%.2f is the area", area);

        scanner.close();
    }
}