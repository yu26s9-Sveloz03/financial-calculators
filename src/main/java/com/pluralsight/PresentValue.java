package com.pluralsight;

import java.util.Scanner;

public class PresentValue {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        // user information
        double monthlyPayout;
        double expectedInterestRate;
        int yearsToPayOut;

        // calculate
        double annuity;

        System.out.print("How much do you want your monthly payout to be? ");
        monthlyPayout = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("What is your expected interest rate? ");
        expectedInterestRate = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("How many years do you expect to payout? ");
        yearsToPayOut = scanner.nextInt();
        scanner.nextLine();

        annuity = calculateAnnuity(monthlyPayout,expectedInterestRate,yearsToPayOut);

        System.out.printf("To fund an annuity that pays $%,.2f monthly for %d years and earns an expected %.2f%% interest, you would need to invest $%,.2f today.",monthlyPayout,yearsToPayOut,expectedInterestRate,annuity);
    }
    public static double calculateAnnuity(double monthlyPayout, double interestRate, int years){
        int n = years * 12;
        double r = interestRate/100/12;
        double p = monthlyPayout;
        double upperHalf = 1 - Math.pow(1 + r, -n);
        double total = p * (upperHalf/r);
        return total;
    }
}
