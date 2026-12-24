
public class EarthVol{
	public static void main(String[] args){
		int radius=6378;
		int pi=3.14;
		
		double volumeInKms=(4/3)*pi*(radius*radius*radius);
		double volumeInMiles=volumeInKms/4.168;
		
		System.out.printf("The volume of the earth in cubic kms is %.2f and in cubic miles is %.2f", volumeInKms, volumeInMiles);
	}
}