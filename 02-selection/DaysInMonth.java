import java.util.Scanner;
public class DaysInMonth{
	public static void main (String[] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the month ");
		int month=input.nextInt();
		String monthName="";
		switch(month){
			case 1: monthName="Jan";break;
			case 2: monthName="Feb";break;
			case 3: monthName="Mar";break;
			case 4: monthName="Apr";break;
			case 5: monthName="May";break;
			case 6: monthName="Jun";break;
			case 7: monthName="Jul";break;
			case 8: monthName="Aug";break;
			case 9: monthName="Sep";break;
			case 10: monthName="Oct";break;
			case 11: monthName="Nov";break;
			case 12: monthName="Dec";break;
		}
		System.out.print("Enter the year ");
		int year=input.nextInt();
		if (month==1||month==3||month==5||month==7||month==8||month==10||month==12)
			System.out.println(monthName+""+year+" had "+31);
		else if(month==4||month==6||month==9||month==11)
			System.out.println(30);
		else if(month==2)
			if(year%4==0 && year %100 !=0 || year%400==0)
				System.out.println(29);
			else
				System.out.println(28);
	}
}
