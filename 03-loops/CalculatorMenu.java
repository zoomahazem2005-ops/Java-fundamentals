import java.util.Scanner;
public class CalculatorMenu{
	public static void main (String[] args){
		Scanner input=new Scanner(System.in);

		int option;
		do{
			System.out.println("Enter first and second numbers");
			double num1=input.nextDouble();
			double num2=input.nextDouble();
			System.out.println("Select an option from the menu");
			System.out.println("1. sum");
			System.out.println("2.sub.");
			System.out.println("3. mult.");
			System.out.println("4.div.");
			System.out.println("0. Exit");
			option=input.nextInt();
			switch(option){
				case 1:
					System.out.println("sum is "+(num1+num2));
					break;
				case 2:
					System.out.println("sub. is "+(num1-num2));
					break;
				case 3:
					System.out.println("mult. is "+(num1*num2));
					break;
				case 4:
					System.out.println("div. is "+(num1/num2));
					break;
				case 0:
					System.out.println("Good Bye");
					break;
				default:
					System.out.println("Not valid");
				}
			}
				while(option!=0);
	}
}




