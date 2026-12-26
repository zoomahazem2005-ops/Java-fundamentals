import java.util.Scanner;
public class MenuCalculator{
	public static void main (String[] args){
		int choice,no1,no2;
		Scanner input= new Scanner(System.in);
		System.out.println("1.Add two no. \t 2.Subtract two no. \t 3.Square of two no.");
		System.out.println ("Enter your choice");
		choice=input.nextInt();
		switch (choice){
			case 1 :
				System.out.println("Add the first no.");
				System.out.println("Add the second no.");
				no1=input.nextInt();
				no2=input.nextInt();
				System.out.println(no1+no2);
				break;
			case 2 :
				System.out.println("Add the first no.");
				System.out.println("Add the second no.");
				no1=input.nextInt();
				no2=input.nextInt();
				System.out.println(no1-no2);
				break;
			case 3 :
				System.out.println("Add first +ve no.");
				no1=input.nextInt();
				System.out.println(no1*no1);
				System.out.println("Add second +ve no.");
				no2=input.nextInt();
				System.out.println(no2*no2);
				break;
			default :
				System.out.println("no. not valid");

		}
	}
}
