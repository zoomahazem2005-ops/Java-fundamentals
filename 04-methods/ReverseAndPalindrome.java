import java.util.Scanner;
public class ReverseAndPalindrome{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number");
		int x=input.nextInt();
		System.out.println("Reverse of the number is "+reverse(x));
		System.out.println("The number "+isPalindrome(x));
	}
	public static int reverse(int n){
		int sum=0;
		while(n!=0){
			int lastDigit=n %10;
			sum=(sum*10)+lastDigit;
			n /= 10;
		}
		return sum;
	}
	public static boolean isPalindrome(int n){
		boolean flag = false;
			if(reverse(n)==n){
				flag=true;
				System.out.println("The number is palindrome");
			}
			else
			System.out.println("The number is not palindrome");
			return flag;
	}
}
