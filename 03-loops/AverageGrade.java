import java.util.Scanner;
public class AverageGrade{
	public static void main (String[] args){
		Scanner input=new Scanner(System.in);
		int  v= 1;
		int grade =0 ;
		int sum=0;
		while(v<=6){
			System.out.printf("Enter the grade no. %d ",v);
			grade = input.nextInt();
			sum+=grade;
			v++;
		}
		System.out.println("The average grade "+((double)sum/6));
	}
}