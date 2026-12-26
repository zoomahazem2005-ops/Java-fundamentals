import java.util.Scanner;
public class SumArray{
	public static void main(String[] args){
		Scanner input =new Scanner (System.in);
		System.out.println("Enter the number of values that you need to sum");
		int size =input.nextInt();
		int[]values=new int[size];
		for(int i=0;i<values.length;i++){
				System.out.println("Enter the value No. "+(i+1));
				values[i]=input.nextInt();
		}
		double sum=0,count=0;
		for(int i=0;i<values.length;i++){
			if (values[i]>0){
				sum+=values[i];
				count++;
			}
		}
		System.out.println("The sum of values is "+sum);
		System.out.println("The average is "+(sum/count));
	}
}
