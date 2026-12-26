import java.util.Scanner;
public class TopStudent{
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Enter the number of students ");
		int x = input.nextInt();
		input.nextLine();
		double maxScore1 = -1, maxScore2 = -1;
		String maxStudent1 = "", maxStudent2 = "";
		for (int i = 0; i < x; i++) {
			System.out.println("Enter the name and score for student no. " + (i + 1));
			String name = input.nextLine();
			double score = input.nextDouble();
			input.nextLine();
			if (score > maxScore1) {
				maxScore2 = maxScore1;
				maxStudent2 = maxStudent1;
				maxScore1 = score;
				maxStudent1 = name;
			}
		}
		System.out.println("Top student is " + maxStudent1);
		System.out.println("And his score is " + maxScore1);
	}
}
