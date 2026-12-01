// Part 01 - For Loop - Number 13
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input a number: ");
        String number = input.nextLine();

        int sum = 0;
        for (int i = 0; i < number.length(); i++) {
            sum += Character.getNumericValue(number.charAt(i));
        }

        System.out.println("The sum of digits of " + number + " is " + sum);

        input.close();
    }
}