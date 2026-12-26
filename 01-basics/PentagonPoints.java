import java.util.Scanner;
public class PentagonPoints{
	public static void main (String[] args){
		Scanner input = new Scanner (System.in);
		System.out.println("Enter the radius");
		double r = input.nextDouble();
		System.out.println("the five coordinates are:");
		double start=90;
		for(int i=0;i<5;i++){
		double alpha=Math.toRadians(start-(i*72));

		double x= r*Math.cos(alpha);
		double y= r*Math.sin(alpha);
		System.out.printf("%.2f,%.2f\n",x,y);
		}
	}
}
