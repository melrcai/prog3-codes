// Part 01 - For Loop - Number 14
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Starting value for ASCII characters: ");
        int start = input.nextInt();

        System.out.print("Ending value for ASCII characters: ");
        int end = input.nextInt();

        System.out.println("\nThe ASCII characters:");
        for (int i = start; i <= end; i++) {
            System.out.println(i + " -- > " + (char) i);
        }

        input.close();
    }
}