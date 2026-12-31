import java.util.Scanner;

public class LeapYearSingleIf {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a year (>= 1582): ");
        int year = scanner.nextInt();

        // Check if the year is within the Gregorian calendar range
        if (year < 1582) {
            System.out.println("Invalid input. The Gregorian calendar starts from 1582.");
        } else {
		
            // Apply leap year rules using single if statement
			if (year >= 1582 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " is a Leap Year.");
			} else {
            System.out.println(year + " is not a Leap Year.");
			}
        }

        scanner.close();
    }
}
