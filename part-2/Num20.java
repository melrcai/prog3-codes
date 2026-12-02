// Part 02 - While Loop - Number 20
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean isValid = false;
        while (!isValid) {
            System.out.print("Enter your Password: ");
            String password = input.nextLine();

            if (password.length() < 6 || password.length() > 16) {
                System.out.println("Invalid Password!");
                continue;
            }

            boolean hasLowercase = false;
            boolean hasUppercase = false;
            boolean hasDigit = false;
            boolean hasSpecialChar = false;

            for (int i = 0; i < password.length(); i++) {
                char ch = password.charAt(i);
                if (Character.isLowerCase(ch)) {
                    hasLowercase = true;
                } else if (Character.isUpperCase(ch)) {
                    hasUppercase = true;
                } else if (Character.isDigit(ch)) {
                    hasDigit = true;
                } else if (ch == '$' || ch == '#' || ch == '@') {
                    hasSpecialChar = true;
                }
            }

            if (hasLowercase && hasUppercase && hasDigit && hasSpecialChar) {
                isValid = true;
                System.out.println("Password Accepted!");
            } else {
                System.out.println("Invalid Password!");
            }
        }

        input.close();
    }
}