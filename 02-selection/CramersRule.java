import java.util.Scanner;
public class CramersRule{
	public static void main (String[] args){
		Scanner input =new Scanner(System.in);
		System.out.println("Enter the value of a b c d e f");
		double a=input.nextDouble();
		double b=input.nextDouble();
		double c=input.nextDouble();
		double d=input.nextDouble();
		double e=input.nextDouble();
		double f=input.nextDouble();
		double z=(a*d)-(b*c);

		if(z!=0){
			double x=((e*d)-(b*f))/z;
			double y=((a*f)-(e*c))/z;
			System.out.println("X= "+x+"Y= "+y);
		}
		else
			System.out.println("not found");

		}
	}
