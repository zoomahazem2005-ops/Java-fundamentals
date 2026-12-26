import java.util.Scanner;
public class PalindromeNumber{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter a number");
		int x=input.nextInt();
		System.out.println("The reverse is : "+reverse(x));
		if(isPallindrome(x)){
			System.out.println("is pallindrome ");
		}
		else
			System.out.println("is not pallindrome ");

	}
	public static int reverse(int x){
		int rev=0;
		while(x!=0){
			rev=(rev*10)+(x%10);
			x/=10;
		}
		return rev;
	}
	public static boolean isPallindrome(int x){
		if(x==reverse(x)){

			return true;
		}
		 return false;
	 }

}
