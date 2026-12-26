import java.util.Scanner;
public class PopulationProjection{
	public static void main (String[] args){
		Scanner input = new Scanner(System.in);
		int years=input.nextInt();
		int days=years*365;
		int hours=days*24;
		int min=hours*60;
		int sec=min*60;
		int birth =sec/7;
		int death = sec/13;
		int imm=sec /45;
		System.out.println("pop. is "+(312032486+birth+imm-death));


	}
}
