// Part 01 - For Loop - Number 17
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input the number of columns: ");
        int columns = input.nextInt();
        System.out.println("\nMultiplication Table up to " + columns + " Columns");

        for (int i = 1; i <= 10; i++) {
            for (int j = 1; j <= columns; j++) {
                System.out.printf("%-10s", i + "x" + j + "=" + (i * j));
            }
            System.out.println();
        }

        input.close();
    }
}