import java.util.Scanner;
public class DisplayTime{
	public static void main(String[] args){
		Scanner input= new Scanner(System.in);
		System.out.println("Enter the time in seconds:");
		int seconds = input.nextInt();
		int min = seconds / 60 ;
		int remin = seconds%60;
		System.out.println("time is :"+min+" min. and "+remin+" sec.");
	}
}