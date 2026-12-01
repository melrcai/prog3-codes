// Part 01 - For Loop - Number 5
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String text = input.nextLine();

        System.out.println("\nShortening the Word");
        for (int i = 0; i < text.length(); i++) {
          System.out.println(text.substring(0, text.length() - i));
        }            

        input.close();
    }
}