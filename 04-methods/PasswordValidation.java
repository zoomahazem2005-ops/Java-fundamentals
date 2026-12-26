import java.util.Scanner;
public class PasswordValidation{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the password ");
		String S=input.next();
		//convert from true and false to valid and not valid
		if(check(S)){
		System.out.println("password is valid");
		}
		else{
			System.out.println("password is not valid");
		}
	}
	public static boolean check (String N){
		//check if the password has at least 8 char.
		if (N.length()<8){
			return false;
		}
		//check if password has char. and digits only
		int count=0;
		for(int i=0;i<N.length();i++){
			char ch=N.charAt(i);
			if(!Character.isLetterOrDigit(ch)){
				return false;
			}
			if(Character.isDigit(ch)){
				count++;
			}
		}
		//check if password has at least two digits
		return count>=2;
	}
}
