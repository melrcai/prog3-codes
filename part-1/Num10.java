// Part 01 - For Loop - Number 10
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num10 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input number of terms: ");
        int numTerms = input.nextInt();

        long sum = 0;
        long term = 0;

        for (int i = 1; i <= numTerms; i++) {
            term = term * 10 + 9;
            sum += term;
            System.out.print(term);
            if (i < numTerms) {
                System.out.print(" ");
            }
        }

        System.out.println();
        System.out.println("The sum of the series is " + sum);

        input.close();
    }
}