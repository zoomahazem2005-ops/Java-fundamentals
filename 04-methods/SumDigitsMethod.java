import java.util.Scanner;
public class SumDigitsMethod{
	public static void main(String[] args){
		Scanner input=new Scanner (System.in);
		System.out.println("Enter the number ");
		long x=input.nextLong();
		System.out.println("The sum of digits is "+sumDigits(x));

	}
	public static int sumDigits(long n){
		int sum=0;
		while (n!=0){
			long lastDigit= n % 10;
			sum+=lastDigit;
			n /= 10;
		}
		return sum;
	}
}
