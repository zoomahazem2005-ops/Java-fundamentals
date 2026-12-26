public class PopulationProjection{
	public static void main (String[] args){
		int population = 1000000;
		int hours = 365*24;
		int min = hours*60;
		int birth= min/5;
		int death = min/20;
		int imm = hours/45;
		int change = birth + imm - death;
		System.out.println("pop. in next year is " + (population + change));
		System.out.println("pop. in next 2 years is " + (population + 2*change));

	}
}