// Part 01 - For Loop - Number 6
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num06 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter any positive integer number: ");
        int n = input.nextInt();

        System.out.println("\nPerfect squares from 1 to " + n);
        System.out.println();

        int count = 0;
        for (int i = 1; i <= n; i++) {
            double sqrt = Math.sqrt(i);
            if (sqrt == (int) sqrt) {
                System.out.println(i + " has square root of " + (int) sqrt);
                count++;
            }
        }

        System.out.println("\nThere are " + count + " perfect square numbers found in the given range.");

        input.close();
    }
}