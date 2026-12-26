import java.util.Scanner;
public class SumUntilNegative{
	public static void main (String[] args){
		Scanner input=new Scanner(System.in);
		double sum=0;
		double v;
		boolean nonNegative=true;
		System.out.println("Enter numbers (negative to stop):");
		while (nonNegative){
			v =input.nextDouble();
			if(v<0)
				nonNegative=false;
			else
				sum+=v;
		}
		System.out.println("Sum of input numbers is "+sum);
	}
}