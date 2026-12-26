import java.util.Scanner;
public class PentagonArea {
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.println("Enter R (radius of pentagon):");
		double R=input.nextDouble();
		double S =2*R* Math.sin((Math.PI)/5);
		double area=(5*Math.pow(S,2))/(4*(Math.tan(Math.PI/5)));
		System.out.printf("area is = %.3f",area);
	}
}

