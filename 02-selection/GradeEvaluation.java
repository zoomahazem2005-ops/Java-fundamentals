import java.util.Scanner;
public class GradeEvaluation{
	public static void main (String[] args){
		int grade;
		Scanner input= new Scanner(System.in);
		System.out.println("Enter your grade :");
		grade =input.nextInt();
		switch(grade/10){
			case 10 :
			case 9 :
				System.out.println("Excellent");
				break;
			case 8 :
				System.out.println("Very good");
				break;
			case 7 :
				System.out.println("good");
				break;
			case 6 :
				System.out.println("passed");
				break;
			default :
				System.out.println("failed");
			}
	}
}
