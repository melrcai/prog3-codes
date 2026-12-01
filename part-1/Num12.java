// Part 01 - For Loop - Number 12
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int largest = Integer.MIN_VALUE; 
        for (int i = 1; i <= 5; i++) {
            System.out.print("Entry Number " + i + " : ");
            int num = input.nextInt();
            if (num > largest) {
                largest = num;
            }
        }

        System.out.println("\nLargest Number is " + largest);

        input.close();
    }
}