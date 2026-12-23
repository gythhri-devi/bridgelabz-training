import java.util.Scanner;

public class VolumeOfCylinder{
    public static void main(String[] args){
		int pi=3.14;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = scanner.nextDouble();
		
		System.out.print("Enter height: ");
        double height = scanner.nextDouble();

        double volume = pi*(radius*radius)*height;

        System.out.printf("%.2f is the volume", volume);

        scanner.close();
    }
}