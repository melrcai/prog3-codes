// Part 02 - While Loop - Number 22
// Programmed by Melissa D. Marcaida 
import java.util.Scanner;
import java.util.Random;
public class Num22 {
    public static void main(String[] args) {
        Random random = new Random();
        int randomNumber = random.nextInt(10) + 1;
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Guess A Number Game!");
        System.out.println("You are given three tries to guess the number!\n");
        int tries = 0;

        while (tries < 3) {
            System.out.print("Guess a number between 1 and 10, Try number " + (tries + 1) + ": ");
            int guess = input.nextInt();

            if (guess == randomNumber) {
                System.out.println("Correct Guess!");
                System.out.println("Job well done!");
                break;
            } else {
                System.out.println("Wrong Guess!");
            }
            tries++;
        }

        if (tries == 3) {
            System.out.println("The correct number is " + randomNumber + ", Better luck next time!");
        }

        input.close();
    }
}