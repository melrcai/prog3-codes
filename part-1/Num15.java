// Part 01 - For Loop - Number 15
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer number: ");
        int n = input.nextInt();
        System.out.println();

        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
            System.out.println("The factorial of " + i + " is " + factorial);
        }

        input.close();
    }
}