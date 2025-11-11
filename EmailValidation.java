import java.util.Scanner;

public class EmailValidation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        // Check if email contains exactly one '@' and at least one '.' after '@'
        int atIndex = email.indexOf('@');
        int lastAtIndex = email.lastIndexOf('@');
        int dotIndex = email.lastIndexOf('.');

        if (atIndex != -1 && atIndex == lastAtIndex && dotIndex > atIndex) {
            System.out.println("Valid email address");
        } else {
            System.out.println("Invalid email address");
        }

    }
}
