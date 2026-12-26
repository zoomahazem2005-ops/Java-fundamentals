import java.util.Scanner;

public class GuessNumberGame {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		int x = (int) (Math.random() * 101);
		int value;
		boolean still = true;
		while (still) {
			System.out.println("Guess the no. between 0 and 100");
			value = input.nextInt();
			if (value > 100) {
				System.out.println("Out of Range!");
				break;
			}
			if (value > x)
				System.out.println("The no. is too high");
			else if (value < x)
				System.out.println("The no. is too low");
			else {
				System.out.println("You win!!");
				still = false;
			}
		}
	}
}
