// Part 02 - While Loop - Number 23
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the Substance's temperature in Celsius: ");
        double temperature = input.nextDouble();

        while (temperature > 102.5) {
            System.out.println();
            System.out.println("The temperature is too high, turn the thermostat down!");
            System.out.println("Wait for 5 minutes and take the temperature again.");
            System.out.println();

            System.out.print("Enter the Substance's temperature in Celsius: ");
            temperature = input.nextDouble();
        }

        System.out.println();
        System.out.println("The temperature is now acceptable.");
        System.out.println("After 30 minutes, check the temperature and run this program again.");

        input.close();
    }
}