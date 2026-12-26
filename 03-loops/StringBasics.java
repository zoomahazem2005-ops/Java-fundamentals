import java.util.Scanner;

public class StringBasics {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a sentense");
        String s=input.nextLine();
        String x = s.toUpperCase();
        System.out.println("Uppercase: "+x);
        System.out.println("Length: "+(s.length()));
        System.out.println("First char is: "+(s.charAt(0)));
    }
}
