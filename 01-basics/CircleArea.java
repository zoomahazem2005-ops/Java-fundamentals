import java.util.Scanner;
public class CircleArea {
	public static void main (String[] args){
		Scanner input= new Scanner(System.in);
		double radius;
		final double PI= 3.14159;

		System.out.println("Enter the radius:");
		radius= input.nextDouble();
		double area= radius*radius*PI;
		System.out.println("The area is: "+area);

		}
	}