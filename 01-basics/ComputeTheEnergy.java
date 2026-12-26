import java.util.Scanner;
public class ComputeTheEnergy{
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.println("Enter water in kilograms");
		double kilograms = input.nextDouble();
		System.out.println("Enter the intial temp.");
		double intialTemp= input.nextDouble();
		System.out.println("Enter the final temp.");
		double finalTemp=input.nextDouble();
		double Q= kilograms*(finalTemp-intialTemp)*4184;
		System.out.println("The energy is "+Q+" joules");






		}
	}