import java.util.Scanner;
public class VowelOrConsonant{
	public static void main (String[] args){
		Scanner input =new Scanner(System.in);
		System.out.println("Enter the character");
		char x = input.next().charAt(0);
		if (Character.isLetter(x)){
			char lower=Character.toLowerCase(x);
			if(lower=='a' || lower=='o'||lower=='u'||lower=='i'||lower=='e')
			System.out.println("is vowel");
			else
			System.out.println("is consonant");
			}
		else
			System.out.println("is not a character");
	}
}
