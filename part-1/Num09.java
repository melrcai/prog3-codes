// Part 01 - For Loop - Number 9
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num09 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input a binary number: ");
        String binary = input.nextLine();

        int decimal = 0;
        int power = 0;

        for (int i = binary.length() - 1; i >= 0; i--) {
            if (binary.charAt(i) == '1') {
                decimal += Math.pow(2, power);
            }
            power++;
        }

        System.out.println("The decimal value of the number is " + decimal);

        input.close();
    }
}