// Part 01 - For Loop - Number 11
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input number of terms to display: ");
        int numTerms = input.nextInt();

        long first = 0;
        long second = 1;

        System.out.println("\nFibonacci series up to " + numTerms + " terms");

        for (int i = 1; i <= numTerms; i++) {
            System.out.print(first);
            if (i < numTerms) {
                System.out.print(" ");
            }
            long next = first + second;
            first = second;
            second = next;
        }

        System.out.println();

        input.close();
    }
}