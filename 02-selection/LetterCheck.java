import java.util.Scanner;
public class LetterCheck {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter your letter");
		char ch =input.next().charAt(0);
		if (ch>='A' && ch<='Z')
			System.out.println(ch+" is uppercase letter");
		else if (ch>='a'&& ch<='z')
			System.out.println(ch+" is lowercase letter");
        else
            System.out.println(ch+" is not a letter");
            System.out.println("Enter the letter");
            char c=input.next().charAt(0); ;
            if (Character.isLowerCase(c))
                System.out.println(c+" is already lowercase");
            else
                System.out.println("The lowercase is "+Character.toLowerCase(c));
    }
}
