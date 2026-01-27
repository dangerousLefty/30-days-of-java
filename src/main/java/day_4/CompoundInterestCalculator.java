package day_4;

import java.util.Map;
import java.util.Scanner;

public class CompoundInterestCalculator {

    public static void interestCalculator(double principal, double interestRate, double years){
        double finalAmount = principal * Math.pow(1 + interestRate, years);
        double interestEarned = finalAmount - principal;

        System.out.print("Final Amount: $");
        System.out.printf("%.2f", finalAmount);
        System.out.println();

        System.out.print("Interest Earned: $");
        System.out.printf("%.2f", interestEarned);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter principal amount: ");
        double principalAmount = scanner.nextDouble();
        //scanner.nextDouble();

        System.out.println("Enter annual interest rate (as decimal): ");
        double interestRate = scanner.nextDouble();
        //scanner.nextDouble();

        System.out.println("Enter time period (years): ");
        double years = scanner.nextDouble();
        //scanner.nextDouble();

        scanner.close();
        interestCalculator(principalAmount, interestRate, years);


        double x = 16;
        System.out.println(Math.sqrt(64));
        System.out.println(Math.pow(2,3));
        System.out.println(x / 2);
    }
}
