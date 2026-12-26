import java.util.Scanner;
public class PrimeCheck{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number ");
		int x=input.nextInt();
		if(prime(x)){
			System.out.println("Is prime");
		}
		else
		System.out.println("Is not prime");

	}
	public static boolean prime(int n){
		if(n<2){
			return false;
		}
		for(int i=2;i<=Math.sqrt(n);i++){
			if(n % i ==0)
					return false;
		}
		return true;
	}
}
