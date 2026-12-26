import java.util.Scanner;
public class FahrenheitToCelsius{
	public static void main(String[] args){
		Scanner input= new Scanner(System.in);
		System.out.println("Enter temp.in Fahrenheit");
		 double temp= input.nextDouble();
		 double celsius= (5.0/9)*(temp-32);
		 System.out.println("your temp. in celsius is ="+celsius);


		}
	}