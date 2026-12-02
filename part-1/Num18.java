// Part 01 - For Loop - Number 18
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the amount: ");
        int amount = input.nextInt();

        int[] denominations = {500, 100, 50, 20, 10, 1};
        for (int i = 0; i < denominations.length; i++) {
            int count = amount / denominations[i];
            if (count > 0) {
                System.out.println(count + " * " + denominations[i] + " = " + (count * denominations[i]));
            }
            amount %= denominations[i];
        }

        input.close();
    }
}