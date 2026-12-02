// Part 01 - For Loop - Number 16
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Input the number of rows: ");
        int rows = input.nextInt();
        System.out.println("Multiplication Table up to " + rows + " Rows");

        System.out.println();

        System.out.print("    ");
        for (int j = 1; j <= 10; j++) {
            System.out.printf("%3d  ", j);
        }
        System.out.println();

        for (int i = 1; i <= rows; i++) {
            System.out.printf(" %2d ", i);
            for (int j = 1; j <= 10; j++) {
                System.out.printf("%3d  ", i * j);
            }
            System.out.println();
        }

        input.close();
    }
}