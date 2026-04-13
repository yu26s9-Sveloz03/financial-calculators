package com.pluralsight;

import java.util.Scanner;

public class FutureValue {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        //user information
        double deposit;
        double interestRate;
        int numberOfYears;

        //calculate
        double futureValue;
        double totalInterestEarned;

        System.out.print("How much would you like to deposit? ");
        deposit = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("What interest rate would you like? ");
        interestRate = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("How many years would you like? ");
        numberOfYears = scanner.nextInt();
        scanner.nextLine();

        futureValue = calculateFutureValue(deposit,interestRate,numberOfYears);
        totalInterestEarned = totalInterest(futureValue,deposit);

        System.out.printf("If you deposit $%,.2f in a CD that earns %.2f%% interest and matures in %d years, your CD's ending balance will be $%,.2f and you would have earned $%.2f in interest.",deposit,interestRate,numberOfYears,futureValue,totalInterestEarned);
    }

    public static double calculateFutureValue(double principal, double interestRate, int numberOfYears ){
        double p = principal;
        double r = interestRate/100;
        int t = numberOfYears;
        double total = p * Math.pow((1 + (r / 365)),(365 * t));
        return total;
    }

    public static double totalInterest(double futureValue, double principal){
        double total = futureValue - principal;
        return total;
    }
}
