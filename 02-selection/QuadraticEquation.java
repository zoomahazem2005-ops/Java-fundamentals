import java.util.Scanner;
public class QuadraticEquation{
	public static void main (String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter a b c: ");
		double a=input.nextDouble();
		double b=input.nextDouble();
		double c=input.nextDouble();
		double d= (Math.pow(b,2))-(4*a*c);
		if(d>0){
			double r1=(-b+(Math.sqrt(d)))/(2*a);
			double r2=(-b-(Math.sqrt(d)))/(2*a);
			System.out.println("Has Two root "+r1+"and "+r2);
		}
		else if(d==0){
			double r3=(-b/(2*a));
			System.out.println("Has one root "+r3);
		}
		else
			System.out.println("Has no root ");
	}
}
