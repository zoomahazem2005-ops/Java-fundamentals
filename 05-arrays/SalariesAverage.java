import java.util.Scanner;
public class SalariesAverage{
	public static void main(String[] args){
		Scanner input =new Scanner (System.in);
		System.out.println("Enter the size of array");
		int size=input.nextInt();
		double[]salaries= new double [size];
		for(int i=0;i<salaries.length;i++){
			System.out.println("Enter salary for employee no. "+(i+1));
			salaries[i]=input.nextDouble();
		}
		double sum=0,average=0;
		for(int i=0;i<salaries.length;i++){
			sum+=salaries[i];
		}
		System.out.println("The sum of salaries is "+sum);
		System.out.println("The average is "+(sum/salaries.length));
	}
}
