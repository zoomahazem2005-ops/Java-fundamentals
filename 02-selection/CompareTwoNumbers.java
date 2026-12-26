import java.util.Scanner;
public class CompareTwoNumbers{
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.println("Enter the two no");
		int x =input.nextInt();
		int y =input.nextInt();
		if (x>0 && y>0){
			if (x>y)
				System.out.println(x+" is greater than"+y);
			else if (x==y)
				System.out.println(x+" is equal to"+y);
					else if (x<y)
				System.out.println(x+" is less than"+y);
		}
	}
}
