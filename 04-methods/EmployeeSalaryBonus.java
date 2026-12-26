import java.util.Scanner;
public class EmployeeSalaryBonus{
	public static void main (String[] args){
		Scanner input=new Scanner(System.in);
		System.out.println("Enter the number of Employee");
		int emp=input.nextInt();
		for(int i=1;i<=emp;i++){
			System.out.println("Enter the name");
			String name =input.next();
			System.out.println("Enter the id");
			int id =input.nextInt();
			System.out.println("Enter the salary");
			double sa =input.nextDouble();
			System.out.println("");
			double salaryb =getSalary(sa);
			System.out.println("The name is: "+name);
			System.out.println("The ID is: "+id);
			System.out.println("The salary is: "+sa);
			System.out.println("The Salary after bonous is: "+salaryb);
			System.out.println("");

		}
	}
	public static double getSalary(double sa){
			sa = (sa*12)+sa;
			return sa;
	}
}