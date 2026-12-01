// Part 01 - For Loop - Number 3
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num03 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input a number of terms: ");
        int n = input.nextInt();
        int sum = 0;

        System.out.println("\nThe first 7 natural numbers are: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
            sum += i;
        }            

        System.out.println("\n");
        System.out.println("The sum of the natural numbers is: " + sum);

        input.close();
    }
}