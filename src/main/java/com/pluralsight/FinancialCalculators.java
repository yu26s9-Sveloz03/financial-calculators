package com.pluralsight;

import java.util.Scanner;

public class FinancialCalculators {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        //whats expected
        double principal;
        double interestRate;
        int loanLength;

        //output
        double monthlyPayment;
        double totalInterest;

        System.out.print("How much would you like to take out? ");
        principal = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("What interest rate would you like? ");
        interestRate = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("What is the loan length? ");
        loanLength = scanner.nextInt();
        scanner.nextLine();

        monthlyPayment = calculateMonthlyPayment(principal,interestRate,loanLength);
        totalInterest = calculateTotalInterest(monthlyPayment,loanLength,principal);

        System.out.printf("A $%,.2f loan at %.3f%% interest for %d years would have a $%,.2f /month payment with a total interest of $%,.2f",principal,interestRate,loanLength,monthlyPayment,totalInterest);
    }

    public static double calculateMonthlyPayment(double principal, double annualInterestRate, int loanTerm) {
        double monthlyInterestRate = annualInterestRate/100/12;
        double monthlyPayments = loanTerm * 12;
        double upperHalf = monthlyInterestRate * Math.pow(1 + monthlyInterestRate,monthlyPayments);
        double lowerHalf = (Math.pow(1 + monthlyInterestRate,monthlyPayments)) - 1;
        double total = principal * (upperHalf/lowerHalf);
        return total;
    }
    public static double calculateTotalInterest(double monthlyPayment, int loanTerm, double principal) {
        int numberOfMonthlyPayments = loanTerm * 12;
        double total = (monthlyPayment * numberOfMonthlyPayments) - principal;
        return total;
    }
}
