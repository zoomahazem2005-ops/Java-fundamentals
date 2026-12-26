import java.util.Scanner;
public class AssignGrades{
	public static void main(String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number of students");
		int n=input.nextInt();
		int[] noOfStudents=new int[n];
		System.out.println("Enter "+n+" scores: ");
		int max=0;
		for (int i=0;i<noOfStudents.length;i++){
			noOfStudents[i]=input.nextInt();
			if(noOfStudents[i]>max){
				max=noOfStudents[i];
			}
		}
		for (int i=0;i<noOfStudents.length;i++){
			char grade;
			if(noOfStudents[i]>=max-10)
				grade='A';
			else if(noOfStudents[i]>=max-20)
				grade='B';
			else if(noOfStudents[i]>=max-30)
				grade='C';
			else if(noOfStudents[i]>=max-40)
				grade='D';
			else
				grade='F';
			System.out.println("Sudent "+i+" score is "+noOfStudents[i]+" and grade is "+grade);
		}
	}
}
