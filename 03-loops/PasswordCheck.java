import java.util.Scanner;

public class PasswordCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pass;
        do{
            System.out.println("Enter the password");
            pass = input.nextInt();
        }while (pass!=1234);
        System.out.println("Accessed your account");
    }
}
