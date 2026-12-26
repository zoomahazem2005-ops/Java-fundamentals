import java.util.Scanner;
public class StudentGradeReport{
	public static void main (String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number of students");
		int num=input.nextInt();
		for(int i=1;i<=num;i++){
			System.out.println("Enter the name");
			String name =input.next();
			System.out.println("Enter The three degrees ");
			double x=input.nextDouble();
			double y=input.nextDouble();
			double z=input.nextDouble();
			double avg=getAvg(x,y,z);
			System.out.println("The name is: "+name);
			System.out.println("The avg is: "+avg);
			System.out.print("The grade is: ");
			getGrade(avg);
			System.out.println("_______________________________________");

		}

	}
	public static double getAvg(double x,double y,double z){
		double avg= (x+y+z)/3;
		return avg;
	}
	public static void getGrade(double avg){
		if (avg>=85)
			System.out.println("A");
		else if(avg>=70)
			System.out.println("B");
		else if(avg>=50)
			System.out.println("C");
		else
			System.out.println("F");
	}
}
