import java.util.Scanner; 

class SpringSeason {
	public static void main(String[] input) { 
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter month (1-12): "); 
		int m = scan.nextInt(); 
		
		System.out.print("Enter day (1-31): "); 
		int d = scan.nextInt();
		
		boolean check = isSpring(m, d); 
		
		if (check) {
			System.out.println("It's a Spring Season");
			} 
		else {
			System.out.println("Not a Spring Season");
			}
		
		scan.close();
		}
	public static boolean isSpring(int m, int d) { 
		if (m == 3 && d >= 20) {
			return true;
			}
		if (m == 4 || m == 5) { 
			return true;
			}
		if (m == 6 && d <= 20) { 
			return true;
			}
		return false;
		}
	}