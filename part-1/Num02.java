// Part 01 - For Loop - Number 2
// Programmed by Melissa D. Marcaida 
public class Num02 {
    public static void main(String[] args) {
        System.out.println("The first ten EVEN natural numbers:");
        int sum = 0;
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + " ");
            sum += i;
        }            
        System.out.println("\n");
        System.out.println("The sum of first ten EVEN natural numbers: " + sum);
    }
}