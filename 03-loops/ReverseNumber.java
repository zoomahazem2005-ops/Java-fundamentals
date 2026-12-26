import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num=input.nextInt();
        int d;
        int rev = 0 ;
        while(num!=0){
            d = num % 10;
            rev =rev*10 + d;
            num = num/10;
        }
        System.out.println("The rev. is "+rev);
    }
}
