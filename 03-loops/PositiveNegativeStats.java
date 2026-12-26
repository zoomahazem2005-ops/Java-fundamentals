import java.util.Scanner;
public class PositiveNegativeStats{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter an integer, the input ends if it is 0: ");
		int x=input.nextInt();
		int countPos=0,countNeg=0,total=0;
		double avg,count=0;
		while(x!=0){
			if(x>0){
				countPos++;
			}
			else if (x<0){
				countNeg++;
			}
			total+=x;
			count++;
			x=input.nextInt();
		}
		avg=(double)total/count;
		System.out.println("The no of positive is "+countPos);
		System.out.println("The no of negative is "+countNeg);
		System.out.println("The total is "+total);
		System.out.println("The average is "+avg);
	}
}



