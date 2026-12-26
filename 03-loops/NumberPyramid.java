import java.util.Scanner;
public class NumberPyramid{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter an integer number from 1 to 15");
		int x =input.nextInt();
		for(int row=1;row<=x;row++){
			for(int s=x;s>row;s--){
				System.out.print("    ");
			}
			for(int i=row;i>=1;i--){
				System.out.printf("%4d",i);
			}
			for(int i=2;i<=row;i++){
				System.out.printf("%4d",i);
			}
			System.out.println();
		}
	}
}

