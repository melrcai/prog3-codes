// Part 02 - While Loop - Number 21
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
public class Num21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("Enter the word: ");
            String word = input.nextLine();

            if (word.equalsIgnoreCase("exit")) {
                System.out.println("Thank you for using this program.");
                break;
            }

            String lowerWord = word.toLowerCase();
            boolean isPalindrome = true;
            int left = 0;
            int right = lowerWord.length() - 1;

            while (left < right) {
                if (lowerWord.charAt(left) != lowerWord.charAt(right)) {
                    isPalindrome = false;
                    break;
                }
                left++;
                right--;
            }

            if (isPalindrome) {
                System.out.println("The word \"" + lowerWord + "\" is a palindrome.");
            } else {
                System.out.println("The word \"" + lowerWord + "\" is not a palindrome.");
            }
            System.out.println();
        }

        input.close();
    }
}