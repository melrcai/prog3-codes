// Part 01 - For Loop - Number 4
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int letters = 0, digits = 0, others = 0, sum = 0;

        System.out.print("Enter a string: ");
        String text = input.nextLine();

        for (int i = 0; i < text.length(); i++) {
          char ch = text.charAt(i);

          if (Character.isLetter(ch)) {
            letters++;
          } else if (Character.isDigit(ch)) {
            digits++; 
          } else {
            others++;
          }
        }            

       sum = letters + digits + others; 

        System.out.println("\nTotal Characters " + sum);
        System.out.println("Letters " + letters);
        System.out.println("Digits " + digits);
        System.out.println("Others " + others);

        input.close();
    }
}