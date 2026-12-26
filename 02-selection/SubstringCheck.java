import java.util.Scanner;
public class SubstringCheck{
	public static void main (String[] args){
		Scanner input =new Scanner(System.in);
		System.out.println("Enter the two strings");
		String s1=input.nextLine();
		String s2=input.nextLine();
		if(s1.contains(s2))
		System.out.println(s2+" is substring from "+s1);
		else if(s2.contains(s1))
		System.out.println(s1+" is substring from "+s2);
		else
		System.out.println("not containing each other ");
	}
}
