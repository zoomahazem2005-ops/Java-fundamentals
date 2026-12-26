import java.util.Scanner;
public class SumAndAverage{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter a three numbers");
		int x=input.nextInt();
		int y=input.nextInt();
		int z=input.nextInt();
		int t=sum(x,y,z);
		double avg=average(x,y,z);
		Display(t,avg);
	}
	public static int sum(int i, int j,int k){
		int result=0;
		result=i+j+k;
		return result;
	}
	public static double average(int i,int j,int k){
		return sum(i,j,k)/3;
	}
	public static void Display(int s,double a){
		System.out.println("The sum of the three numbers is "+s);
		System.out.println("The average of the tree numbers is "+a);
	}
}
