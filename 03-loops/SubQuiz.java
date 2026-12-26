import java.util.Scanner;
public class SubQuiz{
	public static void main (String[] args){
		final int NO_OF_QU= 5;
		int correctCount=0;
		int count=0;
		long startTime=System.currentTimeMillis();
		String output="";
		Scanner input= new Scanner (System.in);

		while (count<NO_OF_QU) {
		int num1= (int)(Math.random()*10);
		int num2= (int)(Math.random()*10);

			if (num1<num2) {
				int temp= num1;
				num1 = num2;
				num2= temp;
		}
		System.out.println("What is "+num1+" - "+num2+" ?");
		int answer =input.nextInt();

		if (num1 - num2== answer) {
			System.out.println("You are correct");
			correctCount++;
		}
		else
		 System.out.println("You are wrong \n "+num1+" - "+num2+" = "+answer+" should be "+(num1-num2));

		count++;

			output += "\n" + num1 + "-" + num2 + "=" + answer + " correct";
	 }
		long endTime=System.currentTimeMillis();
		long testTime= endTime -startTime;
		System.out.println("Correct count is "+correctCount+"\nTest time is "+testTime/1000+" seconds\n"+output);
	}
}

