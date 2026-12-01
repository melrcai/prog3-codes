// Part 01 - For Loop - Number 8
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num08 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int n = input.nextInt();

        System.out.println("\nPrime and composite classification from 1 to " + n);
        System.out.println("Number      Result");

        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                System.out.println("     " + i + "      it is neither prime nor composite.");
            } else {
                boolean isPrime = true;
                for (int j = 2; j <= i / 2; j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    System.out.println("     " + i + "      it is a prime number.");
                } else {
                    System.out.println("     " + i + "      it is a composite number.");
                }
            }
        }

        input.close();
    }
}