import java.util.Scanner;
public class PalindromeRecursion{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("moon is palind?"+ispalind("moon"));
	}
	public static boolean ispalind(String s){
		if(s.length()<=1)
			return true;
		else if (s.charAt(0)!=s.charAt(s.length()-1))
			return false;
		else
			return ispalind(s.substring(1,s.length()-1));
	}
}
