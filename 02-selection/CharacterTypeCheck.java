import java.util.Scanner;
public class CharacterTypeCheck{
	public static void main (String[] args){
		Scanner input =new Scanner(System.in);
		System.out.println("Enter the character");
		char x=input.next().charAt(0);
		if(Character.isUpperCase(x))
			System.out.println("is upper case");
		else if(Character.isLowerCase(x))
			System.out.println("is lower case");
		else if(Character.isDigit(x))
			System.out.println("is digit");
		else
		System.out.println("is a special character");
	}
}
