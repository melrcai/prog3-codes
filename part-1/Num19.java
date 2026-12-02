// Part 01 - For Loop - Number 19
// Programmed by Melissa D. Marcaida 
public class Num19 {
    public static void main(String[] args) {
        System.out.printf("%-4s    %-12s    %-8s    %-13s%n",
                "Year", "Principal", "Interest", "New Principal");

        double principal = 1000.00;
        for (int year = 1; year <= 10; year++) {
            double interest = principal * 0.05;
            double newPrincipal = principal + interest;

            System.out.printf("%4d    %,12.2f    %,8.2f    %,13.2f%n",
                    year, principal, interest, newPrincipal);
            principal = newPrincipal;
        }
    }
}