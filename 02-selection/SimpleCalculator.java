import java.util.Scanner;
public class SimpleCalculator{
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.println("Enter the operator / + - * %");
		String R=input.next();
		System.out.println("Enter n1");
		double n1=input.nextDouble();
		System.out.println("Enter n2");
		double n2=input.nextDouble();
		switch(R){
			case "/" :System.out.println("Result "+(n1/n2));
			break;
			case "+" :System.out.println("Result "+(n1+n2));
			break;
			case "-" :System.out.println("Result "+(n1-n2));
			break;
			case "*" :System.out.println("Result "+(n1*n2));
			break;
			case "%" :System.out.println("Result "+(n1%n2));
			break;
			default :System.out.println("Operator not valid");
			}

	}
}