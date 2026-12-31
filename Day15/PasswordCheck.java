import java.util.Scanner;
public class PasswordCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Password: ");
        String password = sc.nextLine();
        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                upper = true;
            }
            else if (Character.isLowerCase(ch)) {
                lower = true;
            }
            else if (Character.isDigit(ch)) {
                digit = true;
            }
        }
        if (upper && lower && digit) {
            System.out.println("Strong Password");
        }
        else {
            System.out.println("Weak Password");
        }
        sc.close();
    }
}
